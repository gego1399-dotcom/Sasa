package org.chromium.net.impl;

import A.B;
import java.time.Duration;
import java.util.List;

/* loaded from: classes.dex */
public abstract class CronetLogger {

    /* loaded from: classes4.dex */
    public static class CronetEngineBuilderInfo {
        private final boolean mBrotiEnabled;
        private final long mCronetInitializationRef;
        private final String mExperimentalOptions;
        private final boolean mHttp2Enabled;
        private final int mHttpCacheMode;
        private final boolean mNetworkQualityEstimatorEnabled;
        private final boolean mPublicKeyPinningBypassForLocalTrustAnchorsEnabled;
        private final boolean mQuicEnabled;
        private final String mStoragePath;
        private final int mThreadPriority;
        private final String mUserAgent;

        public CronetEngineBuilderInfo(boolean z5, String str, String str2, boolean z6, boolean z10, boolean z11, int i10, String str3, boolean z12, int i11, long j10) {
            this.mPublicKeyPinningBypassForLocalTrustAnchorsEnabled = z5;
            this.mUserAgent = str;
            this.mStoragePath = str2;
            this.mQuicEnabled = z6;
            this.mHttp2Enabled = z10;
            this.mBrotiEnabled = z11;
            this.mHttpCacheMode = i10;
            this.mExperimentalOptions = str3;
            this.mNetworkQualityEstimatorEnabled = z12;
            this.mThreadPriority = i11;
            this.mCronetInitializationRef = j10;
        }

        public long getCronetInitializationRef() {
            return this.mCronetInitializationRef;
        }

        public String getExperimentalOptions() {
            return this.mExperimentalOptions;
        }

        public int getHttpCacheMode() {
            return this.mHttpCacheMode;
        }

        public String getStoragePath() {
            return this.mStoragePath;
        }

        public int getThreadPriority() {
            return this.mThreadPriority;
        }

        public String getUserAgent() {
            return this.mUserAgent;
        }

        public boolean isBrotliEnabled() {
            return this.mBrotiEnabled;
        }

        public boolean isHttp2Enabled() {
            return this.mHttp2Enabled;
        }

        public boolean isNetworkQualityEstimatorEnabled() {
            return this.mNetworkQualityEstimatorEnabled;
        }

        public boolean isPublicKeyPinningBypassForLocalTrustAnchorsEnabled() {
            return this.mPublicKeyPinningBypassForLocalTrustAnchorsEnabled;
        }

        public boolean isQuicEnabled() {
            return this.mQuicEnabled;
        }
    }

    public static final class CronetEngineBuilderInitializedInfo {
        public CronetVersion apiVersion;
        public Author author;
        public Boolean creationSuccessful;
        public long cronetInitializationRef;
        public CronetVersion implVersion;
        public int uid;
        public int engineBuilderCreatedLatencyMillis = -1;
        public CronetSource source = CronetSource.CRONET_SOURCE_UNSPECIFIED;

        public enum Author {
            API,
            IMPL
        }
    }

    /* loaded from: classes4.dex */
    public static final class CronetInitializedInfo {
        public String cronetImplVersion;
        public long cronetInitializationRef;
        public List<Long> httpFlagsNames;
        public Boolean httpFlagsSuccessful;
        public List<Long> httpFlagsValues;
        public int engineCreationLatencyMillis = -1;
        public int engineAsyncLatencyMillis = -1;
        public int httpFlagsLatencyMillis = -1;
        public CronetSource source = CronetSource.CRONET_SOURCE_UNSPECIFIED;
    }

    public enum CronetSource {
        CRONET_SOURCE_UNSPECIFIED,
        CRONET_SOURCE_STATICALLY_LINKED,
        CRONET_SOURCE_PLAY_SERVICES,
        CRONET_SOURCE_FALLBACK,
        CRONET_SOURCE_PLATFORM,
        CRONET_SOURCE_FAKE
    }

    /* loaded from: classes4.dex */
    public static class CronetTrafficInfo {
        private final CronetSource mCronetSource;
        private final String mCronetVersion;
        private final boolean mDidConnectionMigrationSucceed;
        private final RequestFailureReason mFailureReason;
        private final boolean mFinalUserCallbackThrew;
        private final Duration mHeadersLatency;
        private final boolean mIsBidiStream;
        private final String mNegotiatedProtocol;
        private final int mNetworkInternalErrorCode;
        private final int mNonfinalUserCallbackExceptionCount;
        private final int mOnUploadReadCount;
        private final int mQuicErrorCode;
        private final int mReadCount;
        private final long mRequestBodySizeInBytes;
        private final long mRequestHeaderSizeInBytes;
        private final long mResponseBodySizeInBytes;
        private final long mResponseHeaderSizeInBytes;
        private final int mResponseStatusCode;
        private final boolean mSocketReused;
        private final int mSource;
        private final RequestTerminalState mTerminalState;
        private final long mTimeToConnectMillis;
        private final long mTimeToEstablishDnsMillis;
        private final long mTimeToEstablishSSLMillis;
        private final long mTimeToSendFirstByteMillis;
        private final Duration mTotalLatency;
        private final int mUid;
        private final boolean mWasConnectionMigrationAttempted;

        /* loaded from: classes.dex */
        public enum RequestFailureReason {
            UNKNOWN,
            NETWORK,
            OTHER
        }

        /* loaded from: classes.dex */
        public enum RequestTerminalState {
            SUCCEEDED,
            ERROR,
            CANCELLED
        }

        public CronetTrafficInfo(long j10, long j11, long j12, long j13, int i10, Duration duration, Duration duration2, String str, boolean z5, boolean z6, RequestTerminalState requestTerminalState, int i11, int i12, int i13, boolean z10, boolean z11, int i14, int i15, int i16, int i17, RequestFailureReason requestFailureReason, boolean z12, String str2, CronetSource cronetSource, long j14, long j15, long j16, long j17) {
            this.mRequestHeaderSizeInBytes = j10;
            this.mRequestBodySizeInBytes = j11;
            this.mResponseHeaderSizeInBytes = j12;
            this.mResponseBodySizeInBytes = j13;
            this.mResponseStatusCode = i10;
            this.mHeadersLatency = duration;
            this.mTotalLatency = duration2;
            this.mNegotiatedProtocol = str;
            this.mWasConnectionMigrationAttempted = z5;
            this.mDidConnectionMigrationSucceed = z6;
            this.mTerminalState = requestTerminalState;
            this.mNonfinalUserCallbackExceptionCount = i11;
            this.mReadCount = i12;
            this.mOnUploadReadCount = i13;
            this.mIsBidiStream = z10;
            this.mFinalUserCallbackThrew = z11;
            this.mUid = i14;
            this.mNetworkInternalErrorCode = i15;
            this.mQuicErrorCode = i16;
            this.mSource = i17;
            this.mFailureReason = requestFailureReason;
            this.mSocketReused = z12;
            this.mCronetVersion = str2;
            this.mCronetSource = cronetSource;
            this.mTimeToEstablishDnsMillis = j14;
            this.mTimeToEstablishSSLMillis = j15;
            this.mTimeToConnectMillis = j16;
            this.mTimeToSendFirstByteMillis = j17;
        }

        public boolean didConnectionMigrationSucceed() {
            return this.mDidConnectionMigrationSucceed;
        }

        public int getConnectionCloseSource() {
            return this.mSource;
        }

        public CronetSource getCronetSource() {
            return this.mCronetSource;
        }

        public String getCronetVersion() {
            return this.mCronetVersion;
        }

        public RequestFailureReason getFailureReason() {
            return this.mFailureReason;
        }

        public boolean getFinalUserCallbackThrew() {
            return this.mFinalUserCallbackThrew;
        }

        public Duration getHeadersLatency() {
            return this.mHeadersLatency;
        }

        public boolean getIsBidiStream() {
            return this.mIsBidiStream;
        }

        public boolean getIsSocketReused() {
            return this.mSocketReused;
        }

        public String getNegotiatedProtocol() {
            return this.mNegotiatedProtocol;
        }

        public int getNetworkInternalErrorCode() {
            return this.mNetworkInternalErrorCode;
        }

        public int getNonfinalUserCallbackExceptionCount() {
            return this.mNonfinalUserCallbackExceptionCount;
        }

        public int getOnUploadReadCount() {
            return this.mOnUploadReadCount;
        }

        public int getQuicErrorCode() {
            return this.mQuicErrorCode;
        }

        public int getReadCount() {
            return this.mReadCount;
        }

        public long getRequestBodySizeInBytes() {
            return this.mRequestBodySizeInBytes;
        }

        public long getRequestHeaderSizeInBytes() {
            return this.mRequestHeaderSizeInBytes;
        }

        public long getResponseBodySizeInBytes() {
            return this.mResponseBodySizeInBytes;
        }

        public long getResponseHeaderSizeInBytes() {
            return this.mResponseHeaderSizeInBytes;
        }

        public int getResponseStatusCode() {
            return this.mResponseStatusCode;
        }

        public RequestTerminalState getTerminalState() {
            return this.mTerminalState;
        }

        public long getTimeToConnectMillis() {
            return this.mTimeToConnectMillis;
        }

        public long getTimeToEstablishDNSMillis() {
            return this.mTimeToEstablishDnsMillis;
        }

        public long getTimeToEstablishSSLMillis() {
            return this.mTimeToEstablishSSLMillis;
        }

        public long getTimeToSendFirstByteMillis() {
            return this.mTimeToSendFirstByteMillis;
        }

        public Duration getTotalLatency() {
            return this.mTotalLatency;
        }

        public int getUid() {
            return this.mUid;
        }

        public boolean wasConnectionMigrationAttempted() {
            return this.mWasConnectionMigrationAttempted;
        }
    }

    public static class CronetVersion {
        private final int mBuildVersion;
        private final int mMajorVersion;
        private final int mMinorVersion;
        private final int mPatchVersion;

        public CronetVersion(String str) {
            String[] split = str.split("\\.");
            this.mMajorVersion = Integer.parseInt(split[0]);
            this.mMinorVersion = Integer.parseInt(split[1]);
            this.mBuildVersion = Integer.parseInt(split[2]);
            this.mPatchVersion = Integer.parseInt(split[3]);
        }

        public int getBuildVersion() {
            return this.mBuildVersion;
        }

        public int getMajorVersion() {
            return this.mMajorVersion;
        }

        public int getMinorVersion() {
            return this.mMinorVersion;
        }

        public int getPatchVersion() {
            return this.mPatchVersion;
        }

        public String toString() {
            int i10 = this.mMajorVersion;
            int i11 = this.mMinorVersion;
            int i12 = this.mBuildVersion;
            int i13 = this.mPatchVersion;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(".");
            sb2.append(i11);
            sb2.append(".");
            sb2.append(i12);
            return B.j(i13, ".", sb2);
        }
    }

    public abstract long generateId();

    public abstract void logCronetEngineBuilderInitializedInfo(CronetEngineBuilderInitializedInfo cronetEngineBuilderInitializedInfo);

    public abstract void logCronetEngineCreation(long j10, CronetEngineBuilderInfo cronetEngineBuilderInfo, CronetVersion cronetVersion, CronetSource cronetSource);

    public abstract void logCronetInitializedInfo(CronetInitializedInfo cronetInitializedInfo);

    public abstract void logCronetTrafficInfo(long j10, CronetTrafficInfo cronetTrafficInfo);
}
