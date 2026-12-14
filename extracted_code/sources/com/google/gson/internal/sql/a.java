package com.google.gson.internal.sql;

import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes.dex */
public final class a extends com.google.gson.internal.bind.b {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33320c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i10, Class cls) {
        super(cls);
        this.f33320c = i10;
    }

    @Override // com.google.gson.internal.bind.b
    public final Date c(Date date) {
        switch (this.f33320c) {
            case 0:
                return new java.sql.Date(date.getTime());
            default:
                return new Timestamp(date.getTime());
        }
    }
}
