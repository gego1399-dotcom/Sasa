package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes.dex */
public final class e implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        selectionResult.localVersion = iVersions.b(context, str);
        int i10 = 1;
        int a2 = iVersions.a(context, str, true);
        selectionResult.remoteVersion = a2;
        int i11 = selectionResult.localVersion;
        if (i11 == 0) {
            i11 = 0;
            if (a2 == 0) {
                i10 = 0;
                selectionResult.selection = i10;
                return selectionResult;
            }
        }
        if (i11 >= a2) {
            i10 = -1;
        }
        selectionResult.selection = i10;
        return selectionResult;
    }
}
