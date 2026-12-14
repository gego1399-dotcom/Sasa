package bk;

import com.huawei.hms.push.constant.RemoteMessageConst;

/* renamed from: bk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC1532d {
    FIELD(null),
    FILE(null),
    PROPERTY(null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null),
    CONSTRUCTOR_PARAMETER(RemoteMessageConst.MessageBody.PARAM),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");


    /* renamed from: a, reason: collision with root package name */
    public final String f23172a;

    EnumC1532d(String str) {
        this.f23172a = str == null ? Cm.l.K(name()) : str;
    }
}
