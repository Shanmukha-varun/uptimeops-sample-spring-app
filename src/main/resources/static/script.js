
const productGrid = document.getElementById("product-grid");
const searchInput = document.getElementById("search");
const categorySelect = document.getElementById("category");
const productCount = document.getElementById("product-count");

let products = [];

const icons = {
    headphones: "🎧",
    keyboard: "⌨️",
    watch: "⌚",
    mouse: "🖱️",
    speaker: "🔊",
    webcam: "📷"
};

const currency = new Intl.NumberFormat("en-IN", {
    style: "currency",
    currency: "INR",
    maximumFractionDigits: 0
});

function createElement(tag, className, text) {
    const element = document.createElement(tag);
    element.className = className;
    element.textContent = text;
    return element;
}

async function loadProducts() {
    try {
        const response = await fetch("/api/products");

        if (!response.ok) {
            throw new Error("Unable to retrieve products");
        }

        products = await response.json();
        renderProducts();

    } catch (error) {
        productGrid.replaceChildren(
            createElement(
                "p",
                "empty-message",
                "Unable to load products. Please try again later."
            )
        );

        productCount.textContent = "Products unavailable";
        console.error(error);
    }
}

function renderProducts() {
    const search = searchInput.value.toLowerCase().trim();
    const category = categorySelect.value;

    const filtered = products.filter(product => {
        const matchesSearch =
            product.name.toLowerCase().includes(search) ||
            product.description.toLowerCase().includes(search);

        const matchesCategory =
            category === "All" ||
            product.category === category;

        return matchesSearch && matchesCategory;
    });

    productCount.textContent =
        `${filtered.length} products`;

    productGrid.replaceChildren();

    if (filtered.length === 0) {
        productGrid.appendChild(
            createElement(
                "p",
                "empty-message",
                "No matching products found."
            )
        );
        return;
    }

    filtered.forEach(product => {
        const card = createElement("article", "product-card", "");

        const icon = createElement(
            "div",
            "product-icon",
            icons[product.icon] || "📦"
        );

        const details = createElement("div", "product-details", "");

        details.append(
            createElement("span", "category-label", product.category),
            createElement("h3", "", product.name),
            createElement("p", "description", product.description),
            createElement("span", "price", currency.format(product.price))
        );

        card.append(icon, details);
        productGrid.appendChild(card);
    });
}

async function checkHealth() {
    const dot = document.getElementById("health-dot");
    const text = document.getElementById("health-text");

    try {
        const response = await fetch("/actuator/health", {
            cache: "no-store",
            signal: AbortSignal.timeout(5000)
        });

        const health = await response.json();

        if (!response.ok || health.status !== "UP") {
            throw new Error("Application unhealthy");
        }

        dot.className = "status-dot up";
        text.textContent = "System Operational";

    } catch (error) {
        dot.className = "status-dot down";
        text.textContent = "Service Unavailable";
    }
}

async function loadVersion() {
    const versionElement = document.getElementById("app-version");

    try {
        const response = await fetch("/api/version", {
            cache: "no-store"
        });

        if (!response.ok) {
            throw new Error("Version information unavailable");
        }

        const data = await response.json();

        versionElement.textContent = `Version ${data.version}`;

    } catch (error) {
        versionElement.textContent = "Version unavailable";
        console.error(error);
    }
}

loadVersion();

searchInput.addEventListener("input", renderProducts);
categorySelect.addEventListener("change", renderProducts);

loadProducts();
checkHealth();

setInterval(checkHealth, 10000);
