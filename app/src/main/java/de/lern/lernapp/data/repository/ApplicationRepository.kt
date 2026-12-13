package de.lern.lernapp.data.repository

import de.lern.lernapp.data.db.ApplicationDao
import de.lern.lernapp.data.model.JobApplication
import kotlinx.coroutines.flow.Flow

class ApplicationRepository(private val dao: ApplicationDao) {

    val allApplications: Flow<List<JobApplication>> = dao.getAllApplications()

    suspend fun saveApplication(application: JobApplication) {
        dao.insertApplication(application)
    }

    suspend fun updateApplication(application: JobApplication) {
        dao.updateApplication(application)
    }

    suspend fun deleteApplication(id: String) {
        dao.deleteApplicationById(id)
    }

    suspend fun getApplicationById(id: String): JobApplication? {
        return dao.getApplicationById(id)
    }
}
