package com.google.gson.internal.bind;

import com.google.gson.y;
import java.util.Date;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: b, reason: collision with root package name */
    public static final a f33245b = new a(Date.class);

    /* renamed from: a, reason: collision with root package name */
    public final Class f33246a;

    public b(Class cls) {
        this.f33246a = cls;
    }

    public final y a(int i10, int i11) {
        DefaultDateTypeAdapter defaultDateTypeAdapter = new DefaultDateTypeAdapter(this, i10, i11);
        y yVar = g.f33265a;
        return new TypeAdapters$31(this.f33246a, defaultDateTypeAdapter);
    }

    public final y b(String str) {
        DefaultDateTypeAdapter defaultDateTypeAdapter = new DefaultDateTypeAdapter(this, str);
        y yVar = g.f33265a;
        return new TypeAdapters$31(this.f33246a, defaultDateTypeAdapter);
    }

    public abstract Date c(Date date);
}
