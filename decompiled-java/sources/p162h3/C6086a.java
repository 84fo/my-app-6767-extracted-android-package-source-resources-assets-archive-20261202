package p162h3;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p120f3.AbstractC4868f;
import p120f3.C4867e;
import p147g3.AbstractC5604e;
import p147g3.C5596a;
import p147g3.C5597a0;
import p147g3.C5598b;
import p147g3.C5599b0;
import p147g3.C5600c;
import p147g3.C5601c0;
import p147g3.C5602d;
import p147g3.C5603d0;
import p147g3.C5605f;
import p147g3.C5606g;
import p147g3.C5607h;
import p147g3.C5608i;
import p147g3.C5609j;
import p147g3.C5610k;
import p147g3.C5611l;
import p147g3.C5612m;
import p147g3.C5613n;
import p147g3.C5614o;
import p147g3.C5615p;
import p147g3.C5616q;
import p147g3.C5617r;
import p147g3.C5618s;
import p147g3.C5619t;
import p147g3.C5620u;
import p147g3.C5621v;
import p147g3.C5622w;
import p147g3.C5623x;
import p147g3.C5624y;
import p147g3.C5625z;
import p208j3.C6726c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h3.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m29992d2 = {"Lh3/a;", "Lh3/b;", "Lg3/e;", "domError", BuildConfig.FLAVOR, "errorMessage", "<init>", "(Lg3/e;Ljava/lang/CharSequence;)V", "f", "Lg3/e;", "b", "()Lg3/e;", "g", "a", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6086a extends C6087b {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5604e domError;

    /* JADX INFO: renamed from: h3.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lh3/a$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, Payload.TYPE, "msg", "Lf3/f;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lf3/f;", "TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", "Ljava/lang/String;", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC4868f m26608a(@NotNull String type, @Nullable String msg) {
            Object objM26612b;
            Intrinsics.checkNotNullParameter(type, "type");
            try {
                C6088c.Companion companion = C6088c.INSTANCE;
                C6086a c6086a = new C6086a(new C5599b0(), null, 2, 0 == true ? 1 : 0);
                if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ABORT_ERROR")) {
                    objM26612b = companion.m26612b(new C5596a(), msg, c6086a);
                } else {
                    if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_CONSTRAINT_ERROR")) {
                        objM26612b = companion.m26612b(new C5598b(), msg, c6086a);
                    } else {
                        if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_CLONE_ERROR")) {
                            objM26612b = companion.m26612b(new C5600c(), msg, c6086a);
                        } else {
                            if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_ERROR")) {
                                objM26612b = companion.m26612b(new C5602d(), msg, c6086a);
                            } else {
                                if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ENCODING_ERROR")) {
                                    objM26612b = companion.m26612b(new C5605f(), msg, c6086a);
                                } else {
                                    if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR")) {
                                        objM26612b = companion.m26612b(new C5606g(), msg, c6086a);
                                    } else {
                                        if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR")) {
                                            objM26612b = companion.m26612b(new C5607h(), msg, c6086a);
                                        } else {
                                            if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_CHARACTER_ERROR")) {
                                                objM26612b = companion.m26612b(new C5608i(), msg, c6086a);
                                            } else {
                                                if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR")) {
                                                    objM26612b = companion.m26612b(new C5609j(), msg, c6086a);
                                                } else {
                                                    if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR")) {
                                                        objM26612b = companion.m26612b(new C5610k(), msg, c6086a);
                                                    } else {
                                                        if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_STATE_ERROR")) {
                                                            objM26612b = companion.m26612b(new C5611l(), msg, c6086a);
                                                        } else {
                                                            if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NAMESPACE_ERROR")) {
                                                                objM26612b = companion.m26612b(new C5612m(), msg, c6086a);
                                                            } else {
                                                                if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NETWORK_ERROR")) {
                                                                    objM26612b = companion.m26612b(new C5613n(), msg, c6086a);
                                                                } else {
                                                                    if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR")) {
                                                                        objM26612b = companion.m26612b(new C5614o(), msg, c6086a);
                                                                    } else {
                                                                        if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_ALLOWED_ERROR")) {
                                                                            objM26612b = companion.m26612b(new C5615p(), msg, c6086a);
                                                                        } else {
                                                                            if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_FOUND_ERROR")) {
                                                                                objM26612b = companion.m26612b(new C5616q(), msg, c6086a);
                                                                            } else {
                                                                                if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_READABLE_ERROR")) {
                                                                                    objM26612b = companion.m26612b(new C5617r(), msg, c6086a);
                                                                                } else {
                                                                                    if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_SUPPORTED_ERROR")) {
                                                                                        objM26612b = companion.m26612b(new C5618s(), msg, c6086a);
                                                                                    } else {
                                                                                        if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPERATION_ERROR")) {
                                                                                            objM26612b = companion.m26612b(new C5619t(), msg, c6086a);
                                                                                        } else {
                                                                                            if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPT_OUT_ERROR")) {
                                                                                                objM26612b = companion.m26612b(new C5620u(), msg, c6086a);
                                                                                            } else {
                                                                                                if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR")) {
                                                                                                    objM26612b = companion.m26612b(new C5621v(), msg, c6086a);
                                                                                                } else {
                                                                                                    if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_READ_ONLY_ERROR")) {
                                                                                                        objM26612b = companion.m26612b(new C5622w(), msg, c6086a);
                                                                                                    } else {
                                                                                                        if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SECURITY_ERROR")) {
                                                                                                            objM26612b = companion.m26612b(new C5623x(), msg, c6086a);
                                                                                                        } else {
                                                                                                            if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SYNTAX_ERROR")) {
                                                                                                                objM26612b = companion.m26612b(new C5624y(), msg, c6086a);
                                                                                                            } else {
                                                                                                                if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TIMEOUT_ERROR")) {
                                                                                                                    objM26612b = companion.m26612b(new C5625z(), msg, c6086a);
                                                                                                                } else {
                                                                                                                    if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR")) {
                                                                                                                        objM26612b = companion.m26612b(new C5597a0(), msg, c6086a);
                                                                                                                    } else {
                                                                                                                        if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_UNKNOWN_ERROR")) {
                                                                                                                            objM26612b = companion.m26612b(new C5599b0(), msg, c6086a);
                                                                                                                        } else {
                                                                                                                            if (Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_VERSION_ERROR")) {
                                                                                                                                objM26612b = companion.m26612b(new C5601c0(), msg, c6086a);
                                                                                                                            } else {
                                                                                                                                if (!Intrinsics.m30301c(type, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR")) {
                                                                                                                                    throw new C6726c();
                                                                                                                                }
                                                                                                                                objM26612b = companion.m26612b(new C5603d0(), msg, c6086a);
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return (AbstractC4868f) objM26612b;
            } catch (C6726c unused) {
                return new C4867e(type, msg);
            }
        }

        public Companion() {
        }
    }

    public /* synthetic */ C6086a(AbstractC5604e abstractC5604e, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC5604e, (i10 & 2) != 0 ? null : charSequence);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final AbstractC5604e getDomError() {
        return this.domError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6086a(@NotNull AbstractC5604e domError, @Nullable CharSequence charSequence) {
        super("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/" + domError.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), charSequence);
        Intrinsics.checkNotNullParameter(domError, "domError");
        this.domError = domError;
    }
}
