package com.deliveryhero.adtechsdk.domain.model;

import com.adjust.sdk.Constants;
import com.deliveryhero.adtechsdk.domain.exception.AggregatedException;
import com.deliveryhero.adtechsdk.domain.exception.TrackingException;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0007\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "", "errorCode", "", "getErrorCode", "()I", "message", "", "getMessage", "()Ljava/lang/String;", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "traceAttributes", "", "getTraceAttributes", "()Ljava/util/Map;", "Error", "AggregatedError", "HttpError", "NetworkTransportError", "TrackingError", "UnsupportedTrackerTagTypeError", "OperationCancelledError", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$AggregatedError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$Error;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$HttpError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$NetworkTransportError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$OperationCancelledError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$TrackingError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$UnsupportedTrackerTagTypeError;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface AdtechSDKError {

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÂ\u0003J\u0019\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u000fHÖ\u0001R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001e"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$AggregatedError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "errors", "", "<init>", "(Ljava/util/List;)V", "errorCode", "", "getErrorCode", "()I", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "message", "", "getMessage", "()Ljava/lang/String;", "traceAttributes", "", "getTraceAttributes", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AggregatedError implements AdtechSDKError {
        private final List<AdtechSDKError> errors;

        /* JADX WARN: Multi-variable type inference failed */
        public AggregatedError(List<? extends AdtechSDKError> errors) {
            Intrinsics.d(errors, "errors");
            this.errors = errors;
        }

        private final List<AdtechSDKError> component1() {
            return this.errors;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AggregatedError copy$default(AggregatedError aggregatedError, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = aggregatedError.errors;
            }
            return aggregatedError.copy(list);
        }

        public final AggregatedError copy(List<? extends AdtechSDKError> errors) {
            Intrinsics.d(errors, "errors");
            return new AggregatedError(errors);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AggregatedError) && Intrinsics.areEqual(this.errors, ((AggregatedError) other).errors);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public int getErrorCode() {
            return 101;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public String getMessage() {
            String message = getThrowable().getMessage();
            return message == null ? "" : message;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Throwable getThrowable() {
            return new AggregatedException(this.errors);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Map<String, String> getTraceAttributes() {
            return z.m(new Pair("error_code", String.valueOf(getErrorCode())));
        }

        public int hashCode() {
            return this.errors.hashCode();
        }

        public String toString() {
            return "AggregatedError(errors=" + this.errors + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\rHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$Error;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "errorCode", "", "getErrorCode", "()I", "message", "", "getMessage", "()Ljava/lang/String;", "traceAttributes", "", "getTraceAttributes", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Error implements AdtechSDKError {
        private final Throwable throwable;

        public Error(Throwable throwable) {
            Intrinsics.d(throwable, "throwable");
            this.throwable = throwable;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = error.throwable;
            }
            return error.copy(th2);
        }

        /* renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final Error copy(Throwable throwable) {
            Intrinsics.d(throwable, "throwable");
            return new Error(throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.throwable, ((Error) other).throwable);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public int getErrorCode() {
            return 100;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public String getMessage() {
            String message = getThrowable().getMessage();
            return message == null ? "" : message;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Throwable getThrowable() {
            return this.throwable;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Map<String, String> getTraceAttributes() {
            return z.m(new Pair("error_code", String.valueOf(getErrorCode())));
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        public String toString() {
            return "Error(throwable=" + this.throwable + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$HttpError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "throwable", "", "<init>", "(ILjava/lang/Throwable;)V", "getStatusCode", "()I", "getThrowable", "()Ljava/lang/Throwable;", "errorCode", "getErrorCode", "message", "", "getMessage", "()Ljava/lang/String;", "traceAttributes", "", "getTraceAttributes", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HttpError implements AdtechSDKError {
        private final int statusCode;
        private final Throwable throwable;

        public HttpError(int i10, Throwable throwable) {
            Intrinsics.d(throwable, "throwable");
            this.statusCode = i10;
            this.throwable = throwable;
        }

        public static /* synthetic */ HttpError copy$default(HttpError httpError, int i10, Throwable th2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = httpError.statusCode;
            }
            if ((i11 & 2) != 0) {
                th2 = httpError.throwable;
            }
            return httpError.copy(i10, th2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getStatusCode() {
            return this.statusCode;
        }

        /* renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final HttpError copy(int statusCode, Throwable throwable) {
            Intrinsics.d(throwable, "throwable");
            return new HttpError(statusCode, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HttpError)) {
                return false;
            }
            HttpError httpError = (HttpError) other;
            return this.statusCode == httpError.statusCode && Intrinsics.areEqual(this.throwable, httpError.throwable);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public int getErrorCode() {
            return 200;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public String getMessage() {
            String message = getThrowable().getMessage();
            return message == null ? "" : message;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Throwable getThrowable() {
            return this.throwable;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Map<String, String> getTraceAttributes() {
            return y.q(new Pair("error_code", String.valueOf(getErrorCode())), new Pair("http_status_code", String.valueOf(this.statusCode)));
        }

        public int hashCode() {
            return this.throwable.hashCode() + (Integer.hashCode(this.statusCode) * 31);
        }

        public String toString() {
            return "HttpError(statusCode=" + this.statusCode + ", throwable=" + this.throwable + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\rHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$NetworkTransportError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "errorCode", "", "getErrorCode", "()I", "message", "", "getMessage", "()Ljava/lang/String;", "traceAttributes", "", "getTraceAttributes", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NetworkTransportError implements AdtechSDKError {
        private final Throwable throwable;

        public NetworkTransportError(Throwable throwable) {
            Intrinsics.d(throwable, "throwable");
            this.throwable = throwable;
        }

        public static /* synthetic */ NetworkTransportError copy$default(NetworkTransportError networkTransportError, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = networkTransportError.throwable;
            }
            return networkTransportError.copy(th2);
        }

        /* renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final NetworkTransportError copy(Throwable throwable) {
            Intrinsics.d(throwable, "throwable");
            return new NetworkTransportError(throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NetworkTransportError) && Intrinsics.areEqual(this.throwable, ((NetworkTransportError) other).throwable);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public int getErrorCode() {
            return 300;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public String getMessage() {
            String message = getThrowable().getMessage();
            return message == null ? "" : message;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Throwable getThrowable() {
            return this.throwable;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Map<String, String> getTraceAttributes() {
            return z.m(new Pair("error_code", String.valueOf(getErrorCode())));
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        public String toString() {
            return "NetworkTransportError(throwable=" + this.throwable + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\rHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$OperationCancelledError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "errorCode", "", "getErrorCode", "()I", "message", "", "getMessage", "()Ljava/lang/String;", "traceAttributes", "", "getTraceAttributes", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OperationCancelledError implements AdtechSDKError {
        private final Throwable throwable;

        public OperationCancelledError(Throwable throwable) {
            Intrinsics.d(throwable, "throwable");
            this.throwable = throwable;
        }

        public static /* synthetic */ OperationCancelledError copy$default(OperationCancelledError operationCancelledError, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                th2 = operationCancelledError.throwable;
            }
            return operationCancelledError.copy(th2);
        }

        /* renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final OperationCancelledError copy(Throwable throwable) {
            Intrinsics.d(throwable, "throwable");
            return new OperationCancelledError(throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OperationCancelledError) && Intrinsics.areEqual(this.throwable, ((OperationCancelledError) other).throwable);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public int getErrorCode() {
            return ServiceStarter.ERROR_UNKNOWN;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public String getMessage() {
            String message = getThrowable().getMessage();
            return message == null ? "" : message;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Throwable getThrowable() {
            return this.throwable;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Map<String, String> getTraceAttributes() {
            return z.m(new Pair("error_code", String.valueOf(getErrorCode())));
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        public String toString() {
            return "OperationCancelledError(throwable=" + this.throwable + ")";
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003HÂ\u0003J%\u0010\u0019\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0011HÖ\u0001R \u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006 "}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$TrackingError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "errors", "", "Lkotlin/Pair;", "Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "<init>", "(Ljava/util/List;)V", "errorCode", "", "getErrorCode", "()I", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "message", "", "getMessage", "()Ljava/lang/String;", "traceAttributes", "", "getTraceAttributes", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TrackingError implements AdtechSDKError {
        private final List<Pair<AdTracker, AdtechSDKError>> errors;

        /* JADX WARN: Multi-variable type inference failed */
        public TrackingError(List<? extends Pair<AdTracker, ? extends AdtechSDKError>> errors) {
            Intrinsics.d(errors, "errors");
            this.errors = errors;
        }

        private final List<Pair<AdTracker, AdtechSDKError>> component1() {
            return this.errors;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TrackingError copy$default(TrackingError trackingError, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = trackingError.errors;
            }
            return trackingError.copy(list);
        }

        public final TrackingError copy(List<? extends Pair<AdTracker, ? extends AdtechSDKError>> errors) {
            Intrinsics.d(errors, "errors");
            return new TrackingError(errors);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackingError) && Intrinsics.areEqual(this.errors, ((TrackingError) other).errors);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public int getErrorCode() {
            return Constants.MINIMAL_ERROR_STATUS_CODE;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public String getMessage() {
            String message = getThrowable().getMessage();
            return message == null ? "" : message;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Throwable getThrowable() {
            return new TrackingException(this.errors);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Map<String, String> getTraceAttributes() {
            return z.m(new Pair("error_code", String.valueOf(getErrorCode())));
        }

        public int hashCode() {
            return this.errors.hashCode();
        }

        public String toString() {
            return "TrackingError(errors=" + this.errors + ")";
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\rHÖ\u0001J\t\u0010 \u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006!"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError$UnsupportedTrackerTagTypeError;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "tagType", "Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerTagType;", "throwable", "", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerTagType;Ljava/lang/Throwable;)V", "getTagType", "()Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerTagType;", "getThrowable", "()Ljava/lang/Throwable;", "errorCode", "", "getErrorCode", "()I", "message", "", "getMessage", "()Ljava/lang/String;", "traceAttributes", "", "getTraceAttributes", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UnsupportedTrackerTagTypeError implements AdtechSDKError {
        private final AdTrackerTagType tagType;
        private final Throwable throwable;

        public UnsupportedTrackerTagTypeError(AdTrackerTagType tagType, Throwable throwable) {
            Intrinsics.d(tagType, "tagType");
            Intrinsics.d(throwable, "throwable");
            this.tagType = tagType;
            this.throwable = throwable;
        }

        public static /* synthetic */ UnsupportedTrackerTagTypeError copy$default(UnsupportedTrackerTagTypeError unsupportedTrackerTagTypeError, AdTrackerTagType adTrackerTagType, Throwable th2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                adTrackerTagType = unsupportedTrackerTagTypeError.tagType;
            }
            if ((i10 & 2) != 0) {
                th2 = unsupportedTrackerTagTypeError.throwable;
            }
            return unsupportedTrackerTagTypeError.copy(adTrackerTagType, th2);
        }

        /* renamed from: component1, reason: from getter */
        public final AdTrackerTagType getTagType() {
            return this.tagType;
        }

        /* renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final UnsupportedTrackerTagTypeError copy(AdTrackerTagType tagType, Throwable throwable) {
            Intrinsics.d(tagType, "tagType");
            Intrinsics.d(throwable, "throwable");
            return new UnsupportedTrackerTagTypeError(tagType, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnsupportedTrackerTagTypeError)) {
                return false;
            }
            UnsupportedTrackerTagTypeError unsupportedTrackerTagTypeError = (UnsupportedTrackerTagTypeError) other;
            return this.tagType == unsupportedTrackerTagTypeError.tagType && Intrinsics.areEqual(this.throwable, unsupportedTrackerTagTypeError.throwable);
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public int getErrorCode() {
            return 401;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public String getMessage() {
            String message = getThrowable().getMessage();
            return message == null ? "" : message;
        }

        public final AdTrackerTagType getTagType() {
            return this.tagType;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Throwable getThrowable() {
            return this.throwable;
        }

        @Override // com.deliveryhero.adtechsdk.domain.model.AdtechSDKError
        public Map<String, String> getTraceAttributes() {
            return y.q(new Pair("error_code", String.valueOf(getErrorCode())), new Pair("tag_type", this.tagType.name()));
        }

        public int hashCode() {
            return this.throwable.hashCode() + (this.tagType.hashCode() * 31);
        }

        public String toString() {
            return "UnsupportedTrackerTagTypeError(tagType=" + this.tagType + ", throwable=" + this.throwable + ")";
        }
    }

    int getErrorCode();

    String getMessage();

    Throwable getThrowable();

    Map<String, String> getTraceAttributes();
}
