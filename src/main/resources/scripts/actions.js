function saveMetadata() {
    const configtype = document.querySelector('input[name="configtype"]:checked');

    if (configtype == null) {
        showMessage("No configuration option is selected!", "error");
        return;
    }

    const metadataconfigtype = document.getElementById("metadataconfigtype").value;
    const entitytypeid = document.getElementById("entitytypeid").value;
    if ((metadataconfigtype == "entity" || metadataconfigtype == "group") && (entitytypeid.length == 0 || entitytypeid == "other")) {
        showMessage("No entity type is selected!", "error");
        return;
    }


    const activeView = document.getElementById("activeview");
    if (document.getElementById("itemtree").classList.contains("hidden")) {
        activeView.value = "entitylist";
    } else {
        activeView.value = "itemtree";
    }
    document.forms.savemetadata.submit();
}
async function deleteMetadata() {
    //TODO add confirmation dialog
    const itemid = document.getElementById("metadataitemid").value;


    const response = await fetch("/uc/settings?action=delete_metadata", {
        method: "POST",
        headers: { 'Content-Type': 'text/plain' },
        body: itemid
    });
    selectItem(itemid);
    if (response.ok) {
        showMessage("Metadata deleted", "info");
    } else {
        showMessage("Response status: " + response.statusText, "error");
    }
}
function loadNodeMembers(id, element) {
    element.innerHTML = "";
    fetch("/uc/settings/treenode/" + id)
        .then(x => x.text())
        .then(y => element.insertAdjacentHTML("afterbegin", y));

}
async function linkItem() {
    const itemid = document.getElementById("metadataitemid").value;
    const linkedid = document.getElementById("popupitemidselected").value;
    const featureid = document.getElementById("featurevalueid").value;

    if (featureid.length == 0) {
        showMessage("No feature selected!", "error");
        return;
    }

    if (linkedid.length == 0) {
        showMessage("No item selected!", "error");
        return;
    }

    const response = await fetch("/uc/settings?action=add_link", {
        method: "POST",
        headers: { 'Content-Type': 'text/plain' },
        body: itemid + "|" + linkedid + "|" + featureid
    });

    document.getElementById("popup").classList.add("hidden");

    if (response.ok) {
        showMessage("Item linked for feature", "info");
    } else {
        showMessage("Response status: " + response.status, "error");
        return;
    }

    selectItemWithParent(itemid, linkedid);

}

async function toggleDarkMode() {
    const darkmode = document.getElementById("darkmode");

    if (darkmode.checked) {
        document.getElementById("csstheme").href = "/uc/settings/css/colors-dark.css";
    } else {
        document.getElementById("csstheme").href = "/uc/settings/css/colors-light.css";
    }

    const response = await fetch("/uc/settings?action=dark_mode", {
        method: "POST",
        headers: { 'Content-Type': 'text/plain' },
        body: darkmode.checked
    });
    if (!response.ok) {
        showMessage("Response status: " + response.statusText, "error");
    }
}

async function toggleExamples() {
    const show = document.getElementById("showexamples");
    if (show.checked) {
        showMessage("Building examples, please wait", "info");
    } else {
        showMessage("Removing examples, please wait", "info");
    }

    const response = await fetch("/uc/settings?action=show_examples", {
        method: "POST",
        headers: { 'Content-Type': 'text/plain' },
        body: show.checked
    });

    document.getElementById("metadatacontainer").innerHTML = "";
    document.getElementById("items").children.itemtree.innerHTML = "";
    document.getElementById("items").children.entitylist.innerHTML = "";

    await fetch("/uc/settings/treeview/")
        .then(x => x.text())
        .then(y => document.getElementById("items").children.itemtree.insertAdjacentHTML("afterbegin", y));
    await fetch("/uc/settings/listview/")
        .then(x => x.text())
        .then(y => document.getElementById("items").children.entitylist.insertAdjacentHTML("afterbegin", y));

    if (response.ok) {
        showMessage("Done", "info");
    } else {
        showMessage("Response status: " + response.statusText, "error");
    }

}


function updateMetadataContainer(config, entityType) {
    var url = "/uc/settings/config/" + config + "/" + document.getElementById("metadataitemid").value;
    if (entityType !== undefined) {
        url += "/" + entityType;
    }

    const metadata = document.getElementById("metadatacontainer");
    metadata.innerHTML = "";
    fetch(url)
        .then(x => x.text())
        .then(y => metadata.insertAdjacentHTML("afterbegin", y));
}


function updatePopupContent() {
    const itemid = document.getElementById("metadataitemid").value;
    const featureid = document.getElementById("featurevalueid").value;
    const searchtext = document.getElementById("popupsearchtext").value;

    var name = "";
    if (searchtext.length > 0) {
        name = encodeURI(searchtext);
    }

    const treeview = document.getElementById("popupitemtree");
    treeview.innerHTML = "";
    fetch("/uc/settings/popup/" + itemid + "/treeview" + "/" + featureid)
        .then(x => x.text())
        .then(y => treeview.insertAdjacentHTML("afterbegin", y));

    const listview = document.getElementById("popupitemlist");
    listview.innerHTML = "";
    fetch("/uc/settings/popup/" + itemid + "/listview" + "/" + featureid + "/" + name)
        .then(x => x.text())
        .then(y => listview.insertAdjacentHTML("afterbegin", y));

}
