document.addEventListener("click", (event) => {
    const customSelects = document.querySelectorAll(".custom-select");
    customSelects.forEach((customSelect) => {
        const isOutsideClick = !customSelect.contains(event.target);
        if (isOutsideClick) {
            dropdownClick(customSelect, false);
        }
    });
});

function loadMetadata(id) {
    document.getElementById("metadatacontainer").innerHTML = "";
    fetch("/uc/settings/metadata/" + id)
        .then(x => x.text())
        .then(y => document.getElementById("metadatacontainer").insertAdjacentHTML("afterbegin", y));


    var treeItems = document.getElementsByClassName("treeitem selected");
    for (let i = 0; i < treeItems.length; i++) {
        treeItems.item(i).classList.remove("selected");
    }

    var listItems = document.getElementsByClassName("listitem selected");
    for (let i = 0; i < listItems.length; i++) {
        listItems.item(i).classList.remove("selected");
    }
    //done when building page
    //document.getElementById("metadataitemid").innerText = id;
}


function showMessage(text, type) {
    const msg = document.getElementById("message");
    msg.innerHTML = text;
    msg.classList.add(type);
    setTimeout(function () {
        msg.classList.remove(type);
    }, 10000);
}

function selectItem(id) {
    selectItemWithParent("", id);
}

function selectItemWithParent(parentid, id) {
    // document.getElementById("metadataitemid").value = id;

    const items = document.getElementById("items");
    items.children.buttons.children.buttonviewtree.classList.add("on");
    items.children.buttons.children.buttonviewlist.classList.remove("on");
    items.children.itemtree.classList.remove("hidden");
    items.children.entitylist.classList.add("hidden");
    items.children.itemtree.innerHTML = "";

    if (parentid == "") {
        fetch("/uc/settings/treeview/" + id)
            .then(x => x.text())
            .then(y => items.children.itemtree.insertAdjacentHTML("afterbegin", y));
    } else {
        fetch("/uc/settings/treeview/" + parentid + "/" + id)
            .then(x => x.text())
            .then(y => items.children.itemtree.insertAdjacentHTML("afterbegin", y));
    }

    loadMetadata(id);

}

function viewList() {
    document.getElementById("entitylist").classList.remove("hidden");
    document.getElementById("itemtree").classList.add("hidden");
    document.getElementById("buttonviewtree").classList.remove("on");
    document.getElementById("buttonviewlist").classList.add("on");
}

function viewTree() {
    document.getElementById("itemtree").classList.remove("hidden");
    document.getElementById("entitylist").classList.add("hidden");
    document.getElementById("buttonviewlist").classList.remove("on");
    document.getElementById("buttonviewtree").classList.add("on");
}

function popupViewList() {
    document.getElementById("popuplistview").classList.remove("hidden");
    document.getElementById("popuptreeview").classList.add("hidden");
    document.getElementById("buttonpopupviewtree").classList.remove("on");
    document.getElementById("buttonpopupviewlist").classList.add("on");
}

function popupViewTree() {
    document.getElementById("popuptreeview").classList.remove("hidden");
    document.getElementById("popuplistview").classList.add("hidden");
    document.getElementById("buttonpopupviewlist").classList.remove("on");
    document.getElementById("buttonpopupviewtree").classList.add("on");
}
