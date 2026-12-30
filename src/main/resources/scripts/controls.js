function buttonDeleteMetadataClick() {
    deleteMetadata();
}

function buttonLinkItemClick() {
    const id = document.getElementById("metadataitemid").value;
    const popup = document.getElementById("popup");
    popup.innerHTML = "";

    fetch("/uc/settings/popup/" + id)
        .then(x => x.text())
        .then(y => document.getElementById("popup").insertAdjacentHTML("afterbegin", y));
    popup.classList.remove("hidden");
}

function buttonPopupSelected() {
    linkItem();
}

async function buttonRemoteClicked(remote) {
    const remoteid = remote.children.remoteid.value;
    const pin = remote.children.remotepincode.children.pincode.value;
    const response = await fetch("/uc/settings?action=install_integration", {
        method: "post", 
        body: remoteid + "|" + pin
    });
    if (response.ok) {
        showMessage("Integration installed", "info");
    } else {
        showMessage("Response status: " + response.statusText, "error");
    }
}

function buttonSaveMetaDataClick() {
    saveMetadata();
}

function dropdownClick(control, expand = null) {
    const dropdown = control.children.selectdropdown;
    const button = control.children.selectbutton;
    const isOpen = expand !== null ? expand : dropdown.classList.contains("hidden");
    dropdown.classList.toggle("hidden", !isOpen);
    button.setAttribute("aria-expanded", isOpen);
};

function dropdownOptionClicked(dropdown) {
    if (dropdown.children.namedItem("entitytypeid") !== null) {
        document.getElementById("entitytypelabel").innerHTML = "Build type";
        updateMetadataContainer(document.getElementById("metadataconfigtype").value, dropdown.children.namedItem("entitytypeid").value);
    }
}

function formSubmitted(e) {
    e.preventDefault();
}
function handleOptionSelect(option) {
    const options = option.parentElement.children;
    for (var opt of options) {
        opt.classList.remove("selected");
    }

    option.classList.add("selected");
    option.parentElement.parentElement.children[0].value = option.children.value.textContent.trim();
    option.parentElement.parentElement.children.selectbutton.children.selectvalue.textContent = option.children.text.textContent.trim();
};

function itemClick(id, item) {
    loadMetadata(id);
    item.classList.add("selected");
}
function linkedItemClick(id) {
    selectItem(id);
} 
function popupItemClick(id, item) {
    document.getElementById("popupitemidselected").value =id;
    item.classList.add("selected");
}

function popupFeatureSelected(element) {
    updatePopupContent();
}

function radioOptionClickedConfigType(configtype) {
    updateMetadataContainer(configtype);
}

function textFilterChanged(text) {
    updatePopupContent();
}

function toggleClicked(toggle) {
    // nothing
}

function toggleSelectOptionClicked(toggle) {
    var toggleAll = document.getElementById("selectedoption_select_all_options");
    if (toggleAll != toggle.querySelector('input') && toggle.querySelector('input').checked) {
        toggleAll.checked = false;
    }
}

function toggleTreeItem(id, element) {
    loadNodeMembers(id, element.parentElement.parentElement.children.members);
    element.parentElement.parentElement.children.members.classList.toggle("hidden");
    if (element.classList.contains("hidden")) {
        // do nothing
    } else if (element.classList.contains("collapsed")) {
        element.classList.remove("collapsed");
        element.classList.add("expanded");
    } else {
        element.classList.remove("expanded");
        element.classList.add("collapsed");
    }
    if (!e) var e = window.event;
    e.cancelBubble = true;
    if (e.stopPropagation) e.stopPropagation();
}

