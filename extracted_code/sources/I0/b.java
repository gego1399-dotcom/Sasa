package I0;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;

/* loaded from: classes3.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6913a;

    /* renamed from: b, reason: collision with root package name */
    public final View f6914b;

    public /* synthetic */ b(View view, int i10) {
        this.f6913a = i10;
        this.f6914b = view;
    }

    @Override // I0.a
    public final void a(int i10) {
        switch (this.f6913a) {
            case 0:
                AndroidComposeView androidComposeView = (AndroidComposeView) this.f6914b;
                if (i10 != 16) {
                    if (i10 != 6) {
                        if (i10 != 13) {
                            if (i10 != 23) {
                                if (i10 != 3) {
                                    if (i10 != 0) {
                                        if (i10 != 17) {
                                            if (i10 != 27) {
                                                if (i10 != 26) {
                                                    if (i10 != 9) {
                                                        if (i10 != 22) {
                                                            if (i10 != 21) {
                                                                if (i10 == 1) {
                                                                    androidComposeView.performHapticFeedback(1);
                                                                    break;
                                                                }
                                                            } else {
                                                                androidComposeView.performHapticFeedback(21);
                                                                break;
                                                            }
                                                        } else {
                                                            androidComposeView.performHapticFeedback(22);
                                                            break;
                                                        }
                                                    } else {
                                                        androidComposeView.performHapticFeedback(9);
                                                        break;
                                                    }
                                                } else {
                                                    androidComposeView.performHapticFeedback(26);
                                                    break;
                                                }
                                            } else {
                                                androidComposeView.performHapticFeedback(27);
                                                break;
                                            }
                                        } else {
                                            androidComposeView.performHapticFeedback(17);
                                            break;
                                        }
                                    } else {
                                        androidComposeView.performHapticFeedback(0);
                                        break;
                                    }
                                } else {
                                    androidComposeView.performHapticFeedback(3);
                                    break;
                                }
                            } else {
                                androidComposeView.performHapticFeedback(23);
                                break;
                            }
                        } else {
                            androidComposeView.performHapticFeedback(13);
                            break;
                        }
                    } else {
                        androidComposeView.performHapticFeedback(6);
                        break;
                    }
                } else {
                    androidComposeView.performHapticFeedback(16);
                    break;
                }
                break;
            default:
                View view = this.f6914b;
                if (i10 != 16) {
                    if (i10 != 6) {
                        if (i10 != 13) {
                            if (i10 != 23) {
                                if (i10 != 3) {
                                    if (i10 != 0) {
                                        if (i10 != 17) {
                                            if (i10 != 27) {
                                                if (i10 != 26) {
                                                    if (i10 != 9) {
                                                        if (i10 != 22) {
                                                            if (i10 != 21) {
                                                                if (i10 == 1) {
                                                                    view.performHapticFeedback(1);
                                                                    break;
                                                                }
                                                            } else {
                                                                view.performHapticFeedback(21);
                                                                break;
                                                            }
                                                        } else {
                                                            view.performHapticFeedback(22);
                                                            break;
                                                        }
                                                    } else {
                                                        view.performHapticFeedback(9);
                                                        break;
                                                    }
                                                } else {
                                                    view.performHapticFeedback(26);
                                                    break;
                                                }
                                            } else {
                                                view.performHapticFeedback(27);
                                                break;
                                            }
                                        } else {
                                            view.performHapticFeedback(17);
                                            break;
                                        }
                                    } else {
                                        view.performHapticFeedback(0);
                                        break;
                                    }
                                } else {
                                    view.performHapticFeedback(3);
                                    break;
                                }
                            } else {
                                view.performHapticFeedback(23);
                                break;
                            }
                        } else {
                            view.performHapticFeedback(13);
                            break;
                        }
                    } else {
                        view.performHapticFeedback(6);
                        break;
                    }
                } else {
                    view.performHapticFeedback(16);
                    break;
                }
                break;
        }
    }
}
