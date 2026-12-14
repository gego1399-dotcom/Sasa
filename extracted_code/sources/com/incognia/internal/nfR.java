package com.incognia.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public abstract class nfR {

    /* renamed from: W, reason: collision with root package name */
    public final Eh f37751W;

    /* renamed from: b, reason: collision with root package name */
    public final C7a f37752b;

    public nfR(C7a c7a, Eh eh2) {
        this.f37752b = c7a;
        this.f37751W = eh2;
    }

    public final boolean b(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        return !contentValues.keySet().isEmpty() && sQLiteDatabase.insert(this.f37751W.gmP(), null, contentValues) >= 0;
    }

    public final void b(SQLiteDatabase sQLiteDatabase, List list) {
        if (list.isEmpty()) {
            return;
        }
        sQLiteDatabase.execSQL("DELETE FROM " + this.f37751W.gmP() + " WHERE " + this.f37751W.sVU() + " IN (" + CollectionsKt.T(list, ",", null, null, FbQ.f35504b, 30) + ");", list.toArray(new Object[0]));
    }
}
