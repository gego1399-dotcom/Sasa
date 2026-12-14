package L6;

/* loaded from: classes3.dex */
final class F extends RuntimeException {
    public F() {
        super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
    }
}
