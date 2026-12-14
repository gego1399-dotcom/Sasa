package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes.dex */
public final class c implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        int b7 = iVersions.b(context, str);
        selectionResult.localVersion = b7;
        if (b7 != 0) {
            selectionResult.selection = -1;
            return selectionResult;
        }
        int a2 = iVersions.a(context, str, true);
        selectionResult.remoteVersion = a2;
        if (a2 != 0) {
            selectionResult.selection = 1;
        }
        return selectionResult;
    }
}
