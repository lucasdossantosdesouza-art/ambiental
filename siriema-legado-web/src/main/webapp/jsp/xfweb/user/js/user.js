function addGroup(){
	oGroup = document.all['group'];
	dGroupsAlternatives = document.all['groupsAlternatives'];	
	for (var o=0;o<dGroupsAlternatives.options.length;o++) {
		itemValue = dGroupsAlternatives.options.item(o).value;
		if (oGroup[oGroup.selectedIndex].value==itemValue) {
			util.WindowExclamation("Esse grupo já foi adicionado.");
			return false;
		}
	}
	util.addOption(dGroupsAlternatives,oGroup[oGroup.selectedIndex],oGroup[oGroup.selectedIndex].value,false); 
}

function delGroups(){
	dGroupsAlternatives = document.all['groupsAlternatives'];	
	while(dGroupsAlternatives.selectedIndex!=-1){
		dGroupsAlternatives[dGroupsAlternatives.selectedIndex]=null;
	}
	return true;
}