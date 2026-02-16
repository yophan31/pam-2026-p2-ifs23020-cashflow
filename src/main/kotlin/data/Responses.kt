package org.delcom.data

import kotlinx.serialization.Serializable
import org.delcom.entities.CashFlow

@Serializable
data class ApiResponse<T>(
    val status: String,
    val message: String,
    val data: T? = null
)

@Serializable
data class CashFlowListResponse(
    val cashFlows: List<CashFlow>,
    val total: Int
)

@Serializable
data class CashFlowResponse(
    val cashFlow: CashFlow
)

@Serializable
data class CashFlowIdResponse(
    val cashFlowId: String
)

@Serializable
data class StringListResponse(
    val types: List<String>? = null,
    val sources: List<String>? = null,
    val labels: List<String>? = null
)