package com.abhi.notification;

import com.abhi.notification.model.Notification;
import com.abhi.notification.model.NotificationPreparationResult;
import com.abhi.notification.queue.NotificationQueue;
import com.abhi.notification.service.NotificationPreparationService;
import com.abhi.notification.service.NotificationService;
import com.abhi.notification.worker.NotificationWorker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.*;

@SpringBootApplication
public class NotificationServiceApplication implements CommandLineRunner {

	@Autowired
	NotificationService notificationService;
	@Autowired
	NotificationPreparationService notificationPreparationService;

	public static void main(String[] args) {
		SpringApplication.run(NotificationServiceApplication.class, args);
	}

	@Override
	public void run(String... args) throws InterruptedException {

		String result = notificationPreparationService
						.prepareNotification(
								"Abhijeet",
								"PAYMENT_SUCCESS"
						);
		System.out.println(result);

//		ThreadPoolExecutor executor = new ThreadPoolExecutor(
//				3,
//				6,
//				0L,
//				TimeUnit.MILLISECONDS,
//				new ArrayBlockingQueue<>(5),
//				new ThreadPoolExecutor.AbortPolicy()
//		);
//
//
//		for(int i = 0; i < 3; i++){
//			executor.submit(
//					new NotificationWorker(notificationService)
//			);
//		}
//
//		for(int i = 0; i <= 1000; i++){
//			Notification notification = new Notification("user-" + i, "hello");
//			NotificationQueue.queue.put(notification);
//		}
//
//		executor.shutdown();
	}
}
