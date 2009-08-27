import java.text.DateFormat;
import java.util.Calendar;
import org.apache.log4j.Logger;

public class Main {

	static Logger log = Logger.getLogger("Main");
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		log.debug("About to daemonize.");
		if (Daemon.daemonize()){
			log.info("Daemonized successfully.");
			log.debug("Initial shutdown status: " + Program.isShutdownRequested());
			while (!Program.isShutdownRequested()){
				log.debug("Looping.." + DateFormat.getDateInstance(DateFormat.FULL).format(Calendar.getInstance().getTime()));
				try {
					Thread.currentThread().sleep(1000);
				} catch (InterruptedException e) {
					log.error("InterruptedException occurred.");
				}
			}
		}
		log.error("Couldn't daemonize.");
	}
}
