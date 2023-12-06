package club.apequest.services;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

@Service
public class PoolInfoService {

	private final MongoTemplate mongoTemplate;

	@Autowired
	public PoolInfoService(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}

	public void fetchConnectionPoolStats() {
		Document command = new Document("connPoolStats", "1");
		String result = mongoTemplate.executeCommand(command).toJson();
		System.out.println("Connection Pool Stats: " + result);
		System.out.println("-----------------------------------------");
	}
}