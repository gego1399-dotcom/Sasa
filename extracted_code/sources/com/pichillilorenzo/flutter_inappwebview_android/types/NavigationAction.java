package com.pichillilorenzo.flutter_inappwebview_android.types;

import A.AbstractC0032a;
import io.sentry.SentryBaseEvent;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class NavigationAction {
    boolean hasGesture;
    boolean isForMainFrame;
    boolean isRedirect;
    URLRequest request;

    public NavigationAction(URLRequest uRLRequest, boolean z5, boolean z6, boolean z10) {
        this.request = uRLRequest;
        this.isForMainFrame = z5;
        this.hasGesture = z6;
        this.isRedirect = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NavigationAction navigationAction = (NavigationAction) obj;
        if (this.isForMainFrame == navigationAction.isForMainFrame && this.hasGesture == navigationAction.hasGesture && this.isRedirect == navigationAction.isRedirect) {
            return this.request.equals(navigationAction.request);
        }
        return false;
    }

    public URLRequest getRequest() {
        return this.request;
    }

    public int hashCode() {
        return (((((this.request.hashCode() * 31) + (this.isForMainFrame ? 1 : 0)) * 31) + (this.hasGesture ? 1 : 0)) * 31) + (this.isRedirect ? 1 : 0);
    }

    public boolean isForMainFrame() {
        return this.isForMainFrame;
    }

    public boolean isHasGesture() {
        return this.hasGesture;
    }

    public boolean isRedirect() {
        return this.isRedirect;
    }

    public void setForMainFrame(boolean z5) {
        this.isForMainFrame = z5;
    }

    public void setHasGesture(boolean z5) {
        this.hasGesture = z5;
    }

    public void setRedirect(boolean z5) {
        this.isRedirect = z5;
    }

    public void setRequest(URLRequest uRLRequest) {
        this.request = uRLRequest;
    }

    public Map<String, Object> toMap() {
        HashMap hashMap = new HashMap();
        hashMap.put(SentryBaseEvent.JsonKeys.REQUEST, this.request.toMap());
        hashMap.put("isForMainFrame", Boolean.valueOf(this.isForMainFrame));
        hashMap.put("hasGesture", Boolean.valueOf(this.hasGesture));
        hashMap.put("isRedirect", Boolean.valueOf(this.isRedirect));
        hashMap.put("navigationType", null);
        hashMap.put("sourceFrame", null);
        hashMap.put("targetFrame", null);
        hashMap.put("shouldPerformDownload", null);
        return hashMap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavigationAction{request=");
        sb2.append(this.request);
        sb2.append(", isForMainFrame=");
        sb2.append(this.isForMainFrame);
        sb2.append(", hasGesture=");
        sb2.append(this.hasGesture);
        sb2.append(", isRedirect=");
        return AbstractC0032a.h(sb2, this.isRedirect, '}');
    }
}
