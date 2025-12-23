const API_BASE = "/api";

async function fetchJson(url, options = {}) {
    const res = await fetch(url, options);
    if (!res.ok) {
        throw new Error(`Request failed: ${res.status}`);
    }
    return res.json();
}

async function loadEvent() {
    const events = await fetchJson(`${API_BASE}/events`);
    const event = events[0];

    if (!event) {
        document.getElementById("event-name").textContent = "No active event";
        return null;
    }

    document.getElementById("event-name").textContent = event.name;
    document.getElementById("event-theme").textContent = event.theme || "";
    document.getElementById("event-start").textContent =
        "Starts at: " + (event.startTime || "").replace("T", " • ");

    return event;
}

async function loadCustomers() {
    const customers = await fetchJson(`${API_BASE}/customers`);
    const body = document.getElementById("customer-body");
    const countSpan = document.getElementById("customer-count");

    body.innerHTML = "";
    countSpan.textContent = customers.length;

    customers.forEach(c => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${c.name}</td>
            <td>${c.age}</td>
            <td>${c.preferredGenre || "-"}</td>
            <td>${c.energyLevel ?? "-"}</td>
        `;
        body.appendChild(tr);
    });
}

async function loadHeadphones() {
    const headphones = await fetchJson(`${API_BASE}/headphones`);
    const body = document.getElementById("headphone-body");
    const countSpan = document.getElementById("headphone-count");

    body.innerHTML = "";
    countSpan.textContent = headphones.length;

    headphones.forEach(h => {
        const status = h.available ? "Available" : "In use";
        const statusClass = h.available ? "status-available" : "status-used";

        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${h.code}</td>
            <td>${h.frequencyChannel || "-"}</td>
            <td>${h.batteryLevel}%</td>
            <td class="${statusClass}">${status}</td>
        `;
        body.appendChild(tr);
    });
}

async function loadStats(eventId) {
    try {
        const stats = await fetchJson(`${API_BASE}/allocations/event/${eventId}/stats`);

        document.getElementById("stat-participants").textContent =
            stats.participants ?? "-";

        const avgBattery = stats.averageBattery ?? 0;
        document.getElementById("stat-battery").textContent =
            avgBattery ? avgBattery.toFixed(1) + "%" : "-";

        const channelUsage = stats.channelUsage || {};
        const channelsText = Object.entries(channelUsage)
            .map(([ch, count]) => `Ch ${ch}: ${count}`)
            .join(" • ") || "-";
        document.getElementById("stat-channels").textContent = channelsText;
    } catch (e) {
        // no stats yet
        document.getElementById("stat-participants").textContent = "-";
        document.getElementById("stat-battery").textContent = "-";
        document.getElementById("stat-channels").textContent = "-";
    }
}

async function runAllocation(eventId) {
    const status = document.getElementById("allocate-status");
    const btn = document.getElementById("allocate-btn");

    try {
        status.textContent = "Running allocation...";
        btn.disabled = true;

        await fetchJson(`${API_BASE}/allocations/event/${eventId}`, {
            method: "POST"
        });

        status.textContent = "Allocation completed successfully ✅";

        // Refresh lists + stats
        await loadHeadphones();
        await loadStats(eventId);
    } catch (e) {
        status.textContent = "Allocation failed: " + e.message;
    } finally {
        btn.disabled = false;
    }
}

document.addEventListener("DOMContentLoaded", async () => {
    try {
        const event = await loadEvent();
        await loadCustomers();
        await loadHeadphones();

        if (event) {
            await loadStats(event.id);

            const btn = document.getElementById("allocate-btn");
            btn.addEventListener("click", () => runAllocation(event.id));
        } else {
            document.getElementById("allocate-btn").disabled = true;
            document.getElementById("allocate-status").textContent =
                "No event found. Create an event via API first.";
        }
    } catch (e) {
        console.error(e);
        document.getElementById("allocate-status").textContent = "Error loading data";
    }
});
