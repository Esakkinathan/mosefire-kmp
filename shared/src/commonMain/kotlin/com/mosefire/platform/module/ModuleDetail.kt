package com.mosefire.platform.module

data class ModuleDetail(
    val id: String,
    val singularName: String,
    val pluralName: String,
    val apiName: String,
    val sequenceNumber: Int,
)

data class SectionDetail(
    val id: String,
    val name: String,
    val sectionSequenceNumber: Int,
    val fieldId: String,
    val fieldSequenceNumber: Int,
    val moduleId: String
)

data class Field(
    val id: String,
    val moduleId: String,
    val name: String,
    val apiName: String,
    val fieldType: String,
    val mandatory: Boolean,
    val sequenceNumber: Int,
    val displayField: Boolean,
    val searchField: Boolean,
    val placeHolder: String,
)