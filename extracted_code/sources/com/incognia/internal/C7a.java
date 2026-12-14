package com.incognia.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Looper;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class C7a extends SQLiteOpenHelper {

    /* renamed from: J, reason: collision with root package name */
    public final AtomicInteger f35226J;

    /* renamed from: W, reason: collision with root package name */
    public final W6 f35227W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f35228b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f35229f9;
    public final Dn gmP;
    public final List sVU;

    public C7a(Context context, W6 w6, String str, List list, Dn dn) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.f35228b = context;
        this.f35227W = w6;
        this.f35229f9 = str;
        this.sVU = list;
        this.gmP = dn;
        this.f35226J = new AtomicInteger(0);
    }

    public final void W(Function1 function1) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return;
        }
        try {
            SQLiteDatabase b7 = b();
            b(b7, new x6x(function1, b7));
            this.f35226J.decrementAndGet();
        } catch (Throwable th2) {
            b(th2);
        }
    }

    public final void b(Function1 function1) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return;
        }
        try {
            function1.invoke(b());
            this.f35226J.decrementAndGet();
        } catch (Throwable th2) {
            b(th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            b(sQLiteDatabase, new A4d(this, sQLiteDatabase));
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (sQLiteDatabase != null) {
            b(sQLiteDatabase, new puj(this, sQLiteDatabase));
        }
    }

    public final void b(SQLiteDatabase sQLiteDatabase, Function0 function0) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
            function0.invoke();
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Throwable th2) {
            try {
                b(th2);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public final SQLiteDatabase b() {
        int i10;
        this.f35226J.incrementAndGet();
        int i11 = 0;
        while (i11 < 6) {
            try {
                return getWritableDatabase();
            } finally {
                if (i11 != i10) {
                }
            }
        }
        return null;
    }

    public final void b(Throwable th2) {
        this.f35226J.set(0);
        try {
            close();
            this.f35228b.deleteDatabase(this.f35229f9);
            this.gmP.b(th2);
        } catch (Throwable th3) {
            this.gmP.b(th3);
        }
    }
}
