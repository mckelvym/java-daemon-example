# Java Daemon Example

## About

Java daemon skeleton with a pidfile, closed standard streams, a shutdown hook and a start/stop script.

## Context

This is an Eclipse project for Java 6 from August 2009.
The design comes from Peter Williams' blog post [Java Daemon](https://barelyenough.org/blog/2005/03/java-daemon/) (2005).
The same daemon code is in assignment 3 and the email server of [internet-application-protocols-cmps598](https://github.com/mckelvym/internet-application-protocols-cmps598).

## Files

- [`Daemon.java`](src/Daemon.java): `daemonize()` reads the pidfile name from the `daemon.pidfile` system property. It deletes the pidfile when the program stops, closes standard output and standard error, and adds a shutdown hook.
- [`Main.java`](src/Main.java): starts the daemon, then writes a log line each second until a shutdown starts.
- [`Program.java`](src/Program.java): keeps the shutdown flag that the shutdown hook sets.
- [`launch_daemon.sh`](launch_daemon.sh): starts `Main` in the background, writes the process ID to `Main.pid`, and stops the process with `stop`.
- [`log4j.properties`](src/log4j.properties): writes the log to the files `log`, `roll_log` and `daily_roll_log` in the current folder.

## Building and running

1. Compile: `javac -cp log4j-1.2.15.jar -d bin src/*.java`.
2. Copy the log configuration: `cp src/log4j.properties bin/`.
3. Start the daemon: `sh launch_daemon.sh`.
4. Read the log: `tail log`.
5. Stop the daemon: `sh launch_daemon.sh stop`.

Known limitation:

- Run the script from the project folder. It looks for the classes in `bin/` and writes `Main.pid` in the current folder.
