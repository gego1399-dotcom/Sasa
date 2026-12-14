package com.pichillilorenzo.flutter_inappwebview_android.types;

import j0.f;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class FindSession {
    private int highlightedResultIndex;
    private int resultCount;
    private int searchResultDisplayStyle = 2;

    public FindSession(int i10, int i11) {
        this.resultCount = i10;
        this.highlightedResultIndex = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FindSession findSession = (FindSession) obj;
            if (this.resultCount == findSession.resultCount && this.highlightedResultIndex == findSession.highlightedResultIndex && this.searchResultDisplayStyle == findSession.searchResultDisplayStyle) {
                return true;
            }
        }
        return false;
    }

    public int getHighlightedResultIndex() {
        return this.highlightedResultIndex;
    }

    public int getResultCount() {
        return this.resultCount;
    }

    public int getSearchResultDisplayStyle() {
        return this.searchResultDisplayStyle;
    }

    public int hashCode() {
        return (((this.resultCount * 31) + this.highlightedResultIndex) * 31) + this.searchResultDisplayStyle;
    }

    public void setHighlightedResultIndex(int i10) {
        this.highlightedResultIndex = i10;
    }

    public void setResultCount(int i10) {
        this.resultCount = i10;
    }

    public void setSearchResultDisplayStyle(int i10) {
        this.searchResultDisplayStyle = i10;
    }

    public Map<String, Object> toMap() {
        HashMap hashMap = new HashMap();
        hashMap.put("resultCount", Integer.valueOf(this.resultCount));
        hashMap.put("highlightedResultIndex", Integer.valueOf(this.highlightedResultIndex));
        hashMap.put("searchResultDisplayStyle", Integer.valueOf(this.searchResultDisplayStyle));
        return hashMap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FindSession{resultCount=");
        sb2.append(this.resultCount);
        sb2.append(", highlightedResultIndex=");
        sb2.append(this.highlightedResultIndex);
        sb2.append(", searchResultDisplayStyle=");
        return f.j(sb2, this.searchResultDisplayStyle, '}');
    }
}
