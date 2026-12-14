package io.sentry;

import io.sentry.protocol.SdkVersion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class SentryReplayOptions extends m1 {
    private static final String CUSTOM_MASKING_INTEGRATION_NAME = "ReplayCustomMasking";
    private static final List<String> DEFAULT_HEADERS = Collections.unmodifiableList(Arrays.asList("Content-Type", "Content-Length", "Accept"));
    public static final int MAX_NETWORK_BODY_SIZE = 153600;
    private BeforeErrorSamplingCallback beforeErrorSampling;
    private boolean captureSurfaceViews;
    private volatile boolean customMaskingTracked;
    private boolean debug;
    private long errorReplayDuration;
    private ReplayFrameObserver frameObserver;
    private int frameRate;
    private boolean networkCaptureBodies;
    private List<String> networkDetailAllowUrls;
    private List<String> networkDetailDenyUrls;
    private List<String> networkRequestHeaders;
    private List<String> networkResponseHeaders;
    private Double onErrorSampleRate;
    private SentryReplayQuality quality;
    private ScreenshotStrategyType screenshotStrategy;
    private SdkVersion sdkVersion;
    private long sessionDuration;
    private Double sessionSampleRate;
    private long sessionSegmentDuration;
    private boolean trackConfiguration;

    /* loaded from: classes4.dex */
    public interface BeforeErrorSamplingCallback {
        boolean execute(SentryEvent sentryEvent, Hint hint);
    }

    /* loaded from: classes4.dex */
    public interface ReplayFrameObserver {
        void onMaskedFrameCaptured(Hint hint, long j10, String str);
    }

    public enum SentryReplayQuality {
        LOW(0.8f, 50000, 10),
        MEDIUM(1.0f, 75000, 30),
        HIGH(1.0f, 100000, 50);

        public final int bitRate;
        public final int screenshotQuality;
        public final float sizeScale;

        SentryReplayQuality(float f6, int i10, int i11) {
            this.sizeScale = f6;
            this.bitRate = i10;
            this.screenshotQuality = i11;
        }

        public String serializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public SentryReplayOptions(boolean z5, SdkVersion sdkVersion) {
        this.customMaskingTracked = false;
        this.quality = SentryReplayQuality.MEDIUM;
        this.frameRate = 1;
        this.errorReplayDuration = 30000L;
        this.sessionSegmentDuration = 5000L;
        this.sessionDuration = 3600000L;
        this.trackConfiguration = true;
        this.debug = false;
        this.screenshotStrategy = ScreenshotStrategyType.PIXEL_COPY;
        this.captureSurfaceViews = false;
        List<String> list = Collections.EMPTY_LIST;
        this.networkDetailAllowUrls = list;
        this.networkDetailDenyUrls = list;
        this.networkCaptureBodies = true;
        List<String> list2 = DEFAULT_HEADERS;
        this.networkRequestHeaders = list2;
        this.networkResponseHeaders = list2;
        if (z5) {
            return;
        }
        this.maskViewClasses.add(m1.TEXT_VIEW_CLASS_NAME);
        this.maskViewClasses.add(m1.IMAGE_VIEW_CLASS_NAME);
        this.maskViewClasses.add(m1.WEB_VIEW_CLASS_NAME);
        this.maskViewClasses.add(m1.VIDEO_VIEW_CLASS_NAME);
        this.maskViewClasses.add(m1.CAMERAX_PREVIEW_VIEW_CLASS_NAME);
        this.maskViewClasses.add(m1.ANDROIDX_MEDIA_VIEW_CLASS_NAME);
        this.maskViewClasses.add(m1.EXOPLAYER_CLASS_NAME);
        this.maskViewClasses.add(m1.EXOPLAYER_STYLED_CLASS_NAME);
        this.sdkVersion = sdkVersion;
    }

    public static List<String> getNetworkDetailsDefaultHeaders() {
        return DEFAULT_HEADERS;
    }

    private static List<String> mergeHeaders(List<String> list, List<String> list2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(list);
        linkedHashSet.addAll(list2);
        return Collections.unmodifiableList(new ArrayList(linkedHashSet));
    }

    @Override // io.sentry.m1
    public void addMaskViewClass(String str) {
        trackCustomMasking();
        super.addMaskViewClass(str);
    }

    public void addUnmaskViewClass(String str) {
        trackCustomMasking();
        this.unmaskViewClasses.add(str);
        this.maskViewClasses.remove(str);
    }

    public BeforeErrorSamplingCallback getBeforeErrorSampling() {
        return this.beforeErrorSampling;
    }

    public long getErrorReplayDuration() {
        return this.errorReplayDuration;
    }

    public ReplayFrameObserver getFrameObserver() {
        return this.frameObserver;
    }

    public int getFrameRate() {
        return this.frameRate;
    }

    public List<String> getNetworkDetailAllowUrls() {
        return this.networkDetailAllowUrls;
    }

    public List<String> getNetworkDetailDenyUrls() {
        return this.networkDetailDenyUrls;
    }

    public List<String> getNetworkRequestHeaders() {
        return this.networkRequestHeaders;
    }

    public List<String> getNetworkResponseHeaders() {
        return this.networkResponseHeaders;
    }

    public Double getOnErrorSampleRate() {
        return this.onErrorSampleRate;
    }

    public SentryReplayQuality getQuality() {
        return this.quality;
    }

    public ScreenshotStrategyType getScreenshotStrategy() {
        return this.screenshotStrategy;
    }

    public SdkVersion getSdkVersion() {
        return this.sdkVersion;
    }

    public long getSessionDuration() {
        return this.sessionDuration;
    }

    public Double getSessionSampleRate() {
        return this.sessionSampleRate;
    }

    public long getSessionSegmentDuration() {
        return this.sessionSegmentDuration;
    }

    public boolean isCaptureSurfaceViews() {
        return this.captureSurfaceViews;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isNetworkCaptureBodies() {
        return this.networkCaptureBodies;
    }

    public boolean isSessionReplayEnabled() {
        return getSessionSampleRate() != null && getSessionSampleRate().doubleValue() > 0.0d;
    }

    public boolean isSessionReplayForErrorsEnabled() {
        return getOnErrorSampleRate() != null && getOnErrorSampleRate().doubleValue() > 0.0d;
    }

    public boolean isTrackConfiguration() {
        return this.trackConfiguration;
    }

    public void setBeforeErrorSampling(BeforeErrorSamplingCallback beforeErrorSamplingCallback) {
        this.beforeErrorSampling = beforeErrorSamplingCallback;
    }

    public void setCaptureSurfaceViews(boolean z5) {
        this.captureSurfaceViews = z5;
    }

    public void setDebug(boolean z5) {
        this.debug = z5;
    }

    public void setFrameObserver(ReplayFrameObserver replayFrameObserver) {
        this.frameObserver = replayFrameObserver;
    }

    @Override // io.sentry.m1
    public void setMaskAllImages(boolean z5) {
        if (!z5) {
            trackCustomMasking();
        }
        super.setMaskAllImages(z5);
    }

    @Override // io.sentry.m1
    public void setMaskAllText(boolean z5) {
        if (!z5) {
            trackCustomMasking();
        }
        super.setMaskAllText(z5);
    }

    public void setNetworkCaptureBodies(boolean z5) {
        this.networkCaptureBodies = z5;
    }

    public void setNetworkDetailAllowUrls(List<String> list) {
        this.networkDetailAllowUrls = Collections.unmodifiableList(new ArrayList(list));
    }

    public void setNetworkDetailDenyUrls(List<String> list) {
        this.networkDetailDenyUrls = Collections.unmodifiableList(new ArrayList(list));
    }

    public void setNetworkRequestHeaders(List<String> list) {
        this.networkRequestHeaders = mergeHeaders(DEFAULT_HEADERS, list);
    }

    public void setNetworkResponseHeaders(List<String> list) {
        this.networkResponseHeaders = mergeHeaders(DEFAULT_HEADERS, list);
    }

    public void setOnErrorSampleRate(Double d7) {
        if (io.sentry.util.a.l(d7, true)) {
            this.onErrorSampleRate = d7;
            return;
        }
        throw new IllegalArgumentException("The value " + d7 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setQuality(SentryReplayQuality sentryReplayQuality) {
        this.quality = sentryReplayQuality;
    }

    public void setScreenshotStrategy(ScreenshotStrategyType screenshotStrategyType) {
        this.screenshotStrategy = screenshotStrategyType;
    }

    public void setSdkVersion(SdkVersion sdkVersion) {
        this.sdkVersion = sdkVersion;
    }

    public void setSessionSampleRate(Double d7) {
        if (io.sentry.util.a.l(d7, true)) {
            this.sessionSampleRate = d7;
            return;
        }
        throw new IllegalArgumentException("The value " + d7 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setTrackConfiguration(boolean z5) {
        this.trackConfiguration = z5;
    }

    @Override // io.sentry.m1
    public void trackCustomMasking() {
        if (this.customMaskingTracked) {
            return;
        }
        this.customMaskingTracked = true;
        io.sentry.util.a.a(CUSTOM_MASKING_INTEGRATION_NAME);
    }

    public SentryReplayOptions(Double d7, Double d8, SdkVersion sdkVersion) {
        this(false, sdkVersion);
        this.sessionSampleRate = d7;
        this.onErrorSampleRate = d8;
        this.sdkVersion = sdkVersion;
    }
}
