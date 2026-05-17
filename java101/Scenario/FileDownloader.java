package Scenario;

class Downloader{
	
	interface API{
		void progress(double percentage);
		void completion();
		void failure();
	}
	
	void APINotifier(double percentage , API api) {
		
		if(percentage == 100) {
			api.completion();
		}
		else if(percentage > 0 && percentage < 100) {
			api.progress(percentage);
		}
		else {
			api.failure();
		}
		
	}
}

class Client implements Downloader.API{

	@Override
	public void progress(double percentage) {
		System.out.println("Downloading .... \nDownloaded "+percentage+"%");
	}
	
	@Override
	public void completion() {
		System.out.println("Download complete");
	}
	
	@Override
	public void failure() {
		System.out.println("Download failed");
	}
}

public class FileDownloader {

	public static void main(String[] args) {
		
		Downloader.API api = new Client();
		Downloader downloader = new Downloader();
		
		downloader.APINotifier(90, api);
		
		downloader.APINotifier(0, api);
		
		downloader.APINotifier(100, api);
		
		downloader.APINotifier(110, api);
	}
}
