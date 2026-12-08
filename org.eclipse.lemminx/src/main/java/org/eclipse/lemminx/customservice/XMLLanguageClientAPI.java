/**
 *  Copyright (c) 2020 Angelo ZERR.
 *  All rights reserved. This program and the accompanying materials
 *  are made available under the terms of the Eclipse Public License v2.0
 *  which accompanies this distribution, and is available at
 *  http://www.eclipse.org/legal/epl-v20.html
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 *  Contributors:
 *  Angelo Zerr <angelo.zerr@gmail.com> - initial API and implementation
 */
package org.eclipse.lemminx.customservice;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.eclipse.lsp4j.ExecuteCommandParams;
import org.eclipse.lsp4j.Range;
import org.eclipse.lsp4j.VersionedTextDocumentIdentifier;
import org.eclipse.lsp4j.jsonrpc.services.JsonNotification;
import org.eclipse.lsp4j.jsonrpc.services.JsonRequest;
import org.eclipse.lsp4j.jsonrpc.services.JsonSegment;
import org.eclipse.lsp4j.services.LanguageClient;

/**
 * XML language client API.
 *
 */
@JsonSegment("xml")
public interface XMLLanguageClientAPI extends LanguageClient {

	/**
	 * Notification to be sent to the client with a list of commands
	 * 
	 * @param command
	 */
	@JsonNotification("actionableNotification")
	default void actionableNotification(ActionableNotification command) {
		throw new UnsupportedOperationException();
	}

	/**
	 * Executes the command on the client which gives an opportunity to execute a
	 * command registered by a different Language Server
	 * 
	 * @param params command execution parameters
	 * @return the result of the command execution
	 */
	@JsonRequest("executeClientCommand")
	default CompletableFuture<Object> executeClientCommand(ExecuteCommandParams params) {
		throw new UnsupportedOperationException();
	}

	@JsonNotification("embeddedDocuments")
	void publishEmbeddedDocuments(EmbeddedDocumentsParams params);

	class EmbeddedDocumentsParams {
		private VersionedTextDocumentIdentifier textDocument;
		private List<EmbeddedDocument> documents;

		public EmbeddedDocumentsParams(VersionedTextDocumentIdentifier textDocument, List<EmbeddedDocument> documents) {
			this.textDocument = textDocument;
			this.documents = documents;
		}

		public VersionedTextDocumentIdentifier getTextDocument() {
			return textDocument;
		}

		public void setTextDocument(VersionedTextDocumentIdentifier textDocument) {
			this.textDocument = textDocument;
		}

		public List<EmbeddedDocument> getDocuments() {
			return documents;
		}

		public void setDocuments(List<EmbeddedDocument> documents) {
			this.documents = documents;
		}
	}

	class EmbeddedDocument {
		private String uri;
		private String languageId;
		private List<Range> ranges;

		public EmbeddedDocument(String uri, String languageId, List<Range> ranges) {
			this.uri = uri;
			this.languageId = languageId;
			this.ranges = ranges;
		}

		public String getUri() {
			return uri;
		}

		public void setUri(String uri) {
			this.uri = uri;
		}

		public String getLanguageId() {
			return languageId;
		}

		public void setLanguageId(String languageId) {
			this.languageId = languageId;
		}

		public List<Range> getRanges() {
			return ranges;
		}

		public void setRanges(List<Range> ranges) {
			this.ranges = ranges;
		}
	}

}