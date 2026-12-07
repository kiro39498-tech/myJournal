package com.benzenebyte.journalApp.repository;

import com.benzenebyte.journalApp.entity.ConfigJournalAppEntity;
import com.benzenebyte.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigJournalAppRepository extends MongoRepository<ConfigJournalAppEntity, ObjectId> {

}
