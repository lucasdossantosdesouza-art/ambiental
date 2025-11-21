<%@ page import="org.quartz.*"%>

<%
try{
	SchedulerFactory schedFact = new org.quartz.impl.StdSchedulerFactory();
	Scheduler sched = schedFact.getScheduler();
	sched.pauseAll();
	response.sendRedirect("../Tools/Default.jsp?type=0&msg=Tarefas paradas com sucesso.");
}
catch(SchedulerException ex){
	response.sendRedirect("../Tools/Default.jsp?type=1&msg="+ex.getMessage());
}

%>
<script>
history.back();
</script>