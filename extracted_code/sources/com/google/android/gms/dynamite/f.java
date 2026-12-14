package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes.dex */
public final class f implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        int a2;
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        int b7 = iVersions.b(context, str);
        selectionResult.localVersion = b7;
        int i10 = 1;
        int i11 = 0;
        if (b7 != 0) {
            a2 = iVersions.a(context, str, false);
            selectionResult.remoteVersion = a2;
        } else {
            a2 = iVersions.a(context, str, true);
            selectionResult.remoteVersion = a2;
        }
        int i12 = selectionResult.localVersion;
        if (i12 != 0) {
            i11 = i12;
        } else if (a2 == 0) {
            i10 = 0;
            selectionResult.selection = i10;
            return selectionResult;
        }
        if (i11 >= a2) {
            i10 = -1;
        }
        selectionResult.selection = i10;
        return selectionResult;
    }
}
