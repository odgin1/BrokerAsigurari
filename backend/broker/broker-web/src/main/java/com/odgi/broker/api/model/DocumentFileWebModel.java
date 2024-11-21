package com.odgi.broker.api.model;

import com.odgi.broker.services.model.DocumentFile;

public record DocumentFileWebModel(byte[] content, String fileLink) {

  public static DocumentFileWebModel from(DocumentFile documentFile) {
    return new DocumentFileWebModel(documentFile.content(), documentFile.fileLink());
  }
}
