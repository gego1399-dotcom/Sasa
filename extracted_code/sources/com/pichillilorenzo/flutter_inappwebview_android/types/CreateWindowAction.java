package com.pichillilorenzo.flutter_inappwebview_android.types;

import A.AbstractC0032a;
import java.util.Map;

/* loaded from: classes4.dex */
public class CreateWindowAction extends NavigationAction {
    boolean isDialog;
    int windowId;

    public CreateWindowAction(URLRequest uRLRequest, boolean z5, boolean z6, boolean z10, int i10, boolean z11) {
        super(uRLRequest, z5, z6, z10);
        this.windowId = i10;
        this.isDialog = z11;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.NavigationAction
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        CreateWindowAction createWindowAction = (CreateWindowAction) obj;
        return this.windowId == createWindowAction.windowId && this.isDialog == createWindowAction.isDialog;
    }

    public int getWindowId() {
        return this.windowId;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.NavigationAction
    public int hashCode() {
        return (((super.hashCode() * 31) + this.windowId) * 31) + (this.isDialog ? 1 : 0);
    }

    public boolean isDialog() {
        return this.isDialog;
    }

    public void setDialog(boolean z5) {
        this.isDialog = z5;
    }

    public void setWindowId(int i10) {
        this.windowId = i10;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.NavigationAction
    public Map<String, Object> toMap() {
        Map<String, Object> map = super.toMap();
        map.put("windowId", Integer.valueOf(this.windowId));
        map.put("isDialog", Boolean.valueOf(this.isDialog));
        map.put("windowFeatures", null);
        return map;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.NavigationAction
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CreateWindowAction{windowId=");
        sb2.append(this.windowId);
        sb2.append(", isDialog=");
        sb2.append(this.isDialog);
        sb2.append(", request=");
        sb2.append(this.request);
        sb2.append(", isForMainFrame=");
        sb2.append(this.isForMainFrame);
        sb2.append(", hasGesture=");
        sb2.append(this.hasGesture);
        sb2.append(", isRedirect=");
        return AbstractC0032a.h(sb2, this.isRedirect, '}');
    }
}
