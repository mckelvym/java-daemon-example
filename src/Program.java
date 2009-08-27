public class Program {
	static private boolean shutdownRequested = false;
	
	static public void shutdown(){
		Program.shutdownRequested = true;
	}
	
	static public boolean isShutdownRequested(){
		return Program.shutdownRequested;
	}
}
