package com.google.android.gms.auth;

import android.content.Intent;
import com.google.android.gms.common.internal.Preconditions;
import yb.C5332a;
import yb.EnumC5338g;

/* loaded from: classes.dex */
public class UserRecoverableAuthException extends C5332a {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f28582c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Intent f28583a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC5338g f28584b;

    public UserRecoverableAuthException(String str, Intent intent) {
        this(str, intent, EnumC5338g.f58485a);
    }

    public UserRecoverableAuthException(String str, Intent intent, EnumC5338g enumC5338g) {
        super(str);
        this.f28583a = intent;
        this.f28584b = (EnumC5338g) Preconditions.checkNotNull(enumC5338g);
    }
}
