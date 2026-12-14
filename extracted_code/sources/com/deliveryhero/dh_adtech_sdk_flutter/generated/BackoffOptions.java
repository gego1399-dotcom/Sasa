package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import Rh.C;
import j0.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/BackoffOptions;", "", "maxRetries", "", "delayFactor", "<init>", "(JJ)V", "getMaxRetries", "()J", "getDelayFactor", "toList", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class BackoffOptions {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long delayFactor;
    private final long maxRetries;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/BackoffOptions$Companion;", "", "<init>", "()V", "fromList", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/BackoffOptions;", "pigeonVar_list", "", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BackoffOptions fromList(List<? extends Object> pigeonVar_list) {
            Intrinsics.d(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj).longValue();
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
            return new BackoffOptions(longValue, ((Long) obj2).longValue());
        }

        private Companion() {
        }
    }

    public BackoffOptions(long j10, long j11) {
        this.maxRetries = j10;
        this.delayFactor = j11;
    }

    public static /* synthetic */ BackoffOptions copy$default(BackoffOptions backoffOptions, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = backoffOptions.maxRetries;
        }
        if ((i10 & 2) != 0) {
            j11 = backoffOptions.delayFactor;
        }
        return backoffOptions.copy(j10, j11);
    }

    /* renamed from: component1, reason: from getter */
    public final long getMaxRetries() {
        return this.maxRetries;
    }

    /* renamed from: component2, reason: from getter */
    public final long getDelayFactor() {
        return this.delayFactor;
    }

    public final BackoffOptions copy(long maxRetries, long delayFactor) {
        return new BackoffOptions(maxRetries, delayFactor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackoffOptions)) {
            return false;
        }
        BackoffOptions backoffOptions = (BackoffOptions) other;
        return this.maxRetries == backoffOptions.maxRetries && this.delayFactor == backoffOptions.delayFactor;
    }

    public final long getDelayFactor() {
        return this.delayFactor;
    }

    public final long getMaxRetries() {
        return this.maxRetries;
    }

    public int hashCode() {
        return Long.hashCode(this.delayFactor) + (Long.hashCode(this.maxRetries) * 31);
    }

    public final List<Object> toList() {
        return CollectionsKt.listOf(Long.valueOf(this.maxRetries), Long.valueOf(this.delayFactor));
    }

    public String toString() {
        return C.l(this.delayFactor, ")", f.n("BackoffOptions(maxRetries=", this.maxRetries, ", delayFactor="));
    }
}
