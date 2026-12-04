package com.sdv.main_feature.domain.usecase

import com.sdv.main_feature.domain.repository.MainRepository
import com.sdv.main_feature.domain.model.NodeUI
import javax.inject.Inject

internal class GetNodeByIdUseCaseImpl @Inject constructor(
    private val mainRepository: MainRepository,
) : GetNodeByIdUseCase {

    override suspend fun invoke(id: Long): NodeUI? = mainRepository.getNodeById(id)
}