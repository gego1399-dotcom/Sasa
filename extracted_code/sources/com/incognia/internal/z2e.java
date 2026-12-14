package com.incognia.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z2e extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f38710W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Pwm f38711b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2e(Pwm pwm, Ref.ObjectRef objectRef) {
        super(1);
        this.f38711b = pwm;
        this.f38710W = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        String str = null;
        Cursor query = sQLiteDatabase.query(this.f38711b.f37751W.gmP(), null, null, null, null, null, null);
        Ref.ObjectRef objectRef = this.f38710W;
        Pwm pwm = this.f38711b;
        yL2 yl2 = yL2.f38684b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (query.moveToNext()) {
            try {
                try {
                    String string = query.getString(query.getColumnIndexOrThrow(yL2.gmP));
                    try {
                        long j10 = query.getLong(query.getColumnIndexOrThrow("_id"));
                        arrayList.add(new XnD(Long.valueOf(j10), string, query.getLong(query.getColumnIndexOrThrow(yL2.sVU)), vkA.b(new JSONObject(ICR.b(query.getString(query.getColumnIndexOrThrow(yL2.f38685f9)))))));
                        str = string;
                    } catch (Throwable unused) {
                        str = string;
                        if (str != null) {
                            arrayList2.add(str);
                        }
                    }
                } catch (Throwable unused2) {
                }
            } finally {
            }
        }
        Unit unit = Unit.INSTANCE;
        query.close();
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getFirst();
        pwm.b(sQLiteDatabase, (List) pair.getSecond());
        objectRef.f50892a = list;
        return unit;
    }
}
