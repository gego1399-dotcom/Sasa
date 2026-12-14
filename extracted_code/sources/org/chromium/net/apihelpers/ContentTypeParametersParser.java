package org.chromium.net.apihelpers;

import java.text.ParseException;
import java.util.AbstractMap;
import java.util.Map;

/* loaded from: classes4.dex */
final class ContentTypeParametersParser {
    private static final String TOKEN_ALLOWED_SPECIAL_CHARS = "!#$%&'*+-.^_`|~";
    private int mCurrentPosition;
    private final String mHeaderValue;

    public static class ContentTypeParametersParserException extends ParseException {
        public ContentTypeParametersParserException(String str, int i10) {
            super(str, i10);
        }
    }

    public ContentTypeParametersParser(String str) {
        this.mHeaderValue = str;
        int indexOf = str.indexOf(59);
        this.mCurrentPosition = indexOf != -1 ? indexOf + 1 : str.length();
    }

    private void advance() throws ContentTypeParametersParserException {
        if (!hasMore()) {
            throw new ContentTypeParametersParserException("End of header reached", this.mCurrentPosition);
        }
        this.mCurrentPosition++;
    }

    private char currentChar() throws ContentTypeParametersParserException {
        if (hasMore()) {
            return this.mHeaderValue.charAt(this.mCurrentPosition);
        }
        throw new ContentTypeParametersParserException("End of header reached", this.mCurrentPosition);
    }

    private String getNextQuotedString() throws ContentTypeParametersParserException {
        int i10 = this.mCurrentPosition;
        if (currentChar() != '\"') {
            throw new ContentTypeParametersParserException("Not a quoted string: expected \" at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
        }
        advance();
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            boolean z5 = false;
            while (hasMore()) {
                if (z5) {
                    if (!isQuotedPairChar(currentChar())) {
                        throw new ContentTypeParametersParserException("Invalid character at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
                    }
                    sb2.append(currentChar());
                    advance();
                } else {
                    if (currentChar() == '\"') {
                        advance();
                        return sb2.toString();
                    }
                    if (currentChar() == '\\') {
                        advance();
                        z5 = true;
                    } else {
                        if (!isQdtextChar(currentChar())) {
                            throw new ContentTypeParametersParserException("Invalid character at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
                        }
                        sb2.append(currentChar());
                        advance();
                    }
                }
            }
            throw new ContentTypeParametersParserException("Unterminated quoted string at " + i10 + ": [" + this.mHeaderValue + "]", i10);
        }
    }

    private String getNextToken() throws ContentTypeParametersParserException {
        int i10 = this.mCurrentPosition;
        while (hasMore() && isTokenCharacter(currentChar())) {
            advance();
        }
        int i11 = this.mCurrentPosition;
        if (i10 != i11) {
            return this.mHeaderValue.substring(i10, i11);
        }
        throw new ContentTypeParametersParserException("Token not found at position " + i10 + ": [" + this.mHeaderValue + "]", i10);
    }

    private static boolean isAscii(char c2) {
        return c2 <= 127;
    }

    private static boolean isQdtextChar(char c2) {
        return (c2 == '\\' || c2 == '\"' || !isQuotedPairChar(c2)) ? false : true;
    }

    private static boolean isQuotedPairChar(char c2) {
        if (isWhitespace(c2)) {
            return true;
        }
        return '!' <= c2 && c2 <= 255 && c2 != 127;
    }

    private static boolean isTokenCharacter(char c2) {
        if (isAscii(c2)) {
            return Character.isLetterOrDigit(c2) || TOKEN_ALLOWED_SPECIAL_CHARS.indexOf(c2) != -1;
        }
        return false;
    }

    private static boolean isWhitespace(char c2) {
        return c2 == '\t' || c2 == ' ';
    }

    private void optionallySkipWhitespace() throws ContentTypeParametersParserException {
        while (hasMore() && isWhitespace(currentChar())) {
            advance();
        }
    }

    public Map.Entry<String, String> getNextParameter() throws ContentTypeParametersParserException {
        optionallySkipWhitespace();
        String nextToken = getNextToken();
        if (currentChar() != '=') {
            throw new ContentTypeParametersParserException("Invalid parameter format: expected = at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
        }
        advance();
        String nextQuotedString = currentChar() == '\"' ? getNextQuotedString() : getNextToken();
        optionallySkipWhitespace();
        if (hasMore()) {
            if (currentChar() != ';') {
                throw new ContentTypeParametersParserException("Invalid parameter format: expected ; at " + this.mCurrentPosition + ": [" + this.mHeaderValue + "]", this.mCurrentPosition);
            }
            advance();
        }
        return new AbstractMap.SimpleEntry(nextToken, nextQuotedString);
    }

    public boolean hasMore() {
        return this.mCurrentPosition < this.mHeaderValue.length();
    }
}
