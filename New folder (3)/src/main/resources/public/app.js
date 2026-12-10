"use strict";

const filterButtons = document.querySelectorAll(".filter-button");
const searchInput = document.querySelector("#book-search");
const bookCards = document.querySelectorAll(".book-card");
const noResults = document.querySelector("#no-results");
let activeCategory = "all";

function updateBooks() {
  const searchTerm = searchInput.value.trim().toLowerCase();
  let visibleCount = 0;

  bookCards.forEach((card) => {
    const categoryMatches = activeCategory === "all" || card.dataset.category === activeCategory;
    const searchMatches = card.dataset.title.includes(searchTerm);
    const visible = categoryMatches && searchMatches;
    card.hidden = !visible;
    if (visible) visibleCount += 1;
  });

  noResults.hidden = visibleCount !== 0;
}

filterButtons.forEach((button) => {
  button.addEventListener("click", () => {
    activeCategory = button.dataset.filter;
    filterButtons.forEach((filterButton) => {
      const selected = filterButton === button;
      filterButton.classList.toggle("active", selected);
      filterButton.setAttribute("aria-pressed", String(selected));
    });
    updateBooks();
  });
});

searchInput.addEventListener("input", updateBooks);
