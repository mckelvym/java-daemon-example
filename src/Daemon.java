
import java.io.File;

import org.apache.log4j.Logger;


public class Daemon {
	
	static Logger log = Logger.getLogger("Daemon");
	
	/**
	 * Detach from standard out and error once startup is complete.
	 */
	static public boolean daemonize(){
		log.debug("Attempting to find daemon pidfile.");
		String daemon_file = System.getProperty("daemon.pidfile");
		if (daemon_file == null){
			log.warn("Daemon pidfile couldn't be found.");
			return false;
		}
		log.info("Daemon pidfile found.");
		new File(daemon_file).deleteOnExit();
		log.info("Closing streams.");
		System.out.close();
		System.err.close();
		log.info("Adding shutdown hook.");
		Runtime.getRuntime().addShutdownHook(
				new Thread() { 
					public void run(){
						Program.shutdown();
					}
				}
			);
		log.debug("Returning.");
		return true;
	}
}
