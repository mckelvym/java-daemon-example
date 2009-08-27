#!/bin/sh

prog=Main
log4j=`find . -name 'log4j*jar'`

launch_daemon()
{
  /bin/sh <<EOF
     java -Ddaemon.pidfile=\\${prog}.pid -cp \\$log4j:bin/ \\${prog} <&- &
     pid=\$!
     echo \${pid}
EOF
}

if [ "$1" = "stop" ] ; then
	if [ -f $prog.pid ] ; then
		pid=`cat $prog.pid`
		echo "Killing $pid."
		kill $pid
	else
		echo "Couldn't find pid file."
	fi
	exit	
fi

daemon_pid=`launch_daemon`
echo "$daemon_pid"
if ps -p "${daemon_pid}" >/dev/null 2>&1
then
  echo "Daemon is running with pid=$daemon_pid."
  echo ${daemon_pid} > $prog.pid
else
  echo "Daemon did not start."
fi
