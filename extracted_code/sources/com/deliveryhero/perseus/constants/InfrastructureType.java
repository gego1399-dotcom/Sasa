package com.deliveryhero.perseus.constants;

import Dj.a;
import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/deliveryhero/perseus/constants/InfrastructureType;", "", "urlPrefix", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUrlPrefix", "()Ljava/lang/String;", "Durable", "Economic", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class InfrastructureType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ InfrastructureType[] $VALUES;
    public static final InfrastructureType Durable = new InfrastructureType("Durable", 0, "/");
    public static final InfrastructureType Economic = new InfrastructureType("Economic", 1, "/econ/");
    private final String urlPrefix;

    private static final /* synthetic */ InfrastructureType[] $values() {
        return new InfrastructureType[]{Durable, Economic};
    }

    static {
        InfrastructureType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private InfrastructureType(String str, int i10, String str2) {
        this.urlPrefix = str2;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static InfrastructureType valueOf(String str) {
        return (InfrastructureType) Enum.valueOf(InfrastructureType.class, str);
    }

    public static InfrastructureType[] values() {
        return (InfrastructureType[]) $VALUES.clone();
    }

    public final String getUrlPrefix() {
        return this.urlPrefix;
    }
}
