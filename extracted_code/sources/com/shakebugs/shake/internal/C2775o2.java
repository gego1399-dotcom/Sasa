package com.shakebugs.shake.internal;

import android.content.res.ColorStateList;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import com.shakebugs.shake.internal.view.ScalingVideoView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.o2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2775o2 extends androidx.recyclerview.widget.G0 {

    /* renamed from: a, reason: collision with root package name */
    private final Function1 f40884a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f40885b;

    /* renamed from: c, reason: collision with root package name */
    private final ShakeThemeLoader f40886c;

    /* renamed from: d, reason: collision with root package name */
    private final MaterialCardView f40887d;

    /* renamed from: e, reason: collision with root package name */
    private final RelativeLayout f40888e;

    /* renamed from: f, reason: collision with root package name */
    private final ImageView f40889f;

    /* renamed from: g, reason: collision with root package name */
    private final ScalingVideoView f40890g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2775o2(View itemView, Function1 function1, Function1 function12) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f40884a = function1;
        this.f40885b = function12;
        ShakeThemeLoader P5 = t7.P();
        this.f40886c = P5;
        MaterialCardView materialCardView = (MaterialCardView) itemView.findViewById(R.id.shake_sdk_video_attachment_root);
        this.f40887d = materialCardView;
        RelativeLayout removeButton = (RelativeLayout) itemView.findViewById(R.id.shake_sdk_remove_file);
        this.f40888e = removeButton;
        ImageView imageView = (ImageView) itemView.findViewById(R.id.shake_sdk_remove_button_bg);
        this.f40889f = imageView;
        ScalingVideoView scalingVideoView = (ScalingVideoView) itemView.findViewById(R.id.shake_sdk_video_preview);
        this.f40890g = scalingVideoView;
        AbstractC2800v1.a(itemView, new J1(this, 0));
        materialCardView.setRadius(P5 != null ? P5.getBorderRadius() : BitmapDescriptorFactory.HUE_RED);
        ColorStateList valueOf = ColorStateList.valueOf(P5 != null ? P5.getBackgroundColor() : 0);
        Intrinsics.c(valueOf, "valueOf(themeLoader?.getBackgroundColor() ?: 0)");
        imageView.setImageTintList(valueOf);
        Intrinsics.c(removeButton, "removeButton");
        int i10 = 1;
        AbstractC2800v1.a(removeButton, new J1(this, i10));
        scalingVideoView.addOnLayoutChangeListener(new Gc.a(i10, this));
        scalingVideoView.setOnPreparedListener(new I1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C2775o2 this$0, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Intrinsics.d(this$0, "this$0");
        this$0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
        mediaPlayer.setVolume(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
    }

    public final void a(Attachment attachment) {
        Intrinsics.d(attachment, "attachment");
        try {
            this.f40890g.setVideoPath(attachment.getEditingFile());
        } catch (Exception unused) {
        }
    }

    private final void a() {
        try {
            this.f40890g.start();
        } catch (Exception unused) {
        }
    }
}
