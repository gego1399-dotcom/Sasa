package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.talabat.R;

/* loaded from: classes.dex */
public class StringResourceValueReader {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f29079a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29080b;

    public StringResourceValueReader(Context context) {
        Preconditions.checkNotNull(context);
        Resources resources = context.getResources();
        this.f29079a = resources;
        this.f29080b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public String getString(String str) {
        Resources resources = this.f29079a;
        int identifier = resources.getIdentifier(str, "string", this.f29080b);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
