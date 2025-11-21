

	var strAlphaNumeric = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	var strAlpha 		= "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	var strNumeric 		= "0123456789";
	
	function validate_checkAlphaNum(checkStr, custom)
	{
		var Valid = true;
		strAlphaNumeric+=custom;
		for (i = 0;  i < checkStr.length;  i++)
		{
			ch = checkStr.charAt(i);
			for (j = 0;  j < strAlphaNumeric.length;  j++)
				if (ch == strAlphaNumeric.charAt(j)) break;
				if (j == strAlphaNumeric.length)
				{
					Valid = false;
					break;
				}
		}
		return Valid;
	}
	
	function validate_checkAlpha(checkStr, custom)
	{
		var Valid = true;
		strAlpha+=custom;
		for (i = 0;  i < checkStr.length;  i++)
		{
			ch = checkStr.charAt(i);
			for (j = 0;  j < strAlpha.length;  j++)
				if (ch == strAlpha.charAt(j)) break;
				if (j == strAlpha.length)
				{
					Valid = false;
					break;
				}
		}
		return Valid;
	}
	
	function validate_checkNumeric(checkStr, custom)
	{
		var Valid = true;
		strNumeric+=custom;
		for (i = 0;  i < checkStr.length;  i++)
		{
			ch = checkStr.charAt(i);
			for (j = 0;  j < strNumeric.length;  j++)
			if (ch == strNumeric.charAt(j)) break;
			if (j == strNumeric.length)
			{
				Valid = false;
				break;
			}
		}
		return Valid;
	}
	
	function checkEmail(checkStr) 
	{
		if (/^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/.test(checkStr))
		{
			return (true)
		}
		return (false)
	}
