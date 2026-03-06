package net.anandSpringBootProject.journalApp.repository;

import net.anandSpringBootProject.journalApp.entity.ConfigJournalAppEntity;
import net.anandSpringBootProject.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigJournalAppRepository extends MongoRepository<ConfigJournalAppEntity, ObjectId> {

}
