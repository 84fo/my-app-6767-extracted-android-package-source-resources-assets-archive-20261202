package p150g6;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import p165h6.C6128q;
import p165h6.C6131t;
import p165h6.NetworkRequestCompat;
import p583y5.C13096d;
import p583y5.C13119o0;
import p583y5.EnumC13090a;
import p583y5.EnumC13101f0;
import p583y5.EnumC13136x;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g6.v1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0007¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010$\u001a\u00020!H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020!H\u0001¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020!2\u0006\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b+\u0010,¨\u0006-"}, m29992d2 = {"Lg6/v1;", BuildConfig.FLAVOR, "<init>", "()V", "Ly5/o0$c;", "state", BuildConfig.FLAVOR, "k", "(Ly5/o0$c;)I", "value", "g", "(I)Ly5/o0$c;", "Ly5/a;", "backoffPolicy", "a", "(Ly5/a;)I", "d", "(I)Ly5/a;", "Ly5/x;", "networkType", "h", "(Ly5/x;)I", "e", "(I)Ly5/x;", "Ly5/f0;", "policy", "i", "(Ly5/f0;)I", "f", "(I)Ly5/f0;", BuildConfig.FLAVOR, "Ly5/d$c;", "triggers", BuildConfig.FLAVOR, "j", "(Ljava/util/Set;)[B", "bytes", "b", "([B)Ljava/util/Set;", "Lh6/s;", "l", "([B)Lh6/s;", "requestCompat", "c", "(Lh6/s;)[B", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5707v1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5707v1 f22556a = new C5707v1();

    /* JADX INFO: renamed from: g6.v1$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22557a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f22558b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f22559c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f22560d;

        static {
            int[] iArr = new int[C13119o0.c.values().length];
            try {
                iArr[C13119o0.c.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C13119o0.c.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C13119o0.c.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C13119o0.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C13119o0.c.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C13119o0.c.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f22557a = iArr;
            int[] iArr2 = new int[EnumC13090a.values().length];
            try {
                iArr2[EnumC13090a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC13090a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f22558b = iArr2;
            int[] iArr3 = new int[EnumC13136x.values().length];
            try {
                iArr3[EnumC13136x.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC13136x.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC13136x.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC13136x.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC13136x.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f22559c = iArr3;
            int[] iArr4 = new int[EnumC13101f0.values().length];
            try {
                iArr4[EnumC13101f0.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[EnumC13101f0.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f22560d = iArr4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m25723a(@NotNull EnumC13090a backoffPolicy) {
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        int i10 = a.f22558b[backoffPolicy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Set<C13096d.c> m25724b(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i10 = objectInputStream.readInt();
                    for (int i11 = 0; i11 < i10; i11++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z10 = objectInputStream.readBoolean();
                        Intrinsics.checkNotNull(uri);
                        linkedHashSet.add(new C13096d.c(uri, z10));
                    }
                    Unit unit = Unit.f28062a;
                    C7713c.m31849a(objectInputStream, null);
                    Unit unit2 = Unit.f28062a;
                    C7713c.m31849a(byteArrayInputStream, null);
                    return linkedHashSet;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(objectInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    C7713c.m31849a(byteArrayInputStream, th4);
                    throw th5;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final byte[] m25725c(@NotNull NetworkRequestCompat requestCompat) {
        Intrinsics.checkNotNullParameter(requestCompat, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequestM26692b = requestCompat.m26692b();
        if (networkRequestM26692b == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] iArrM26696c = C6131t.m26696c(networkRequestM26692b);
                int[] iArrM26695b = C6131t.m26695b(networkRequestM26692b);
                objectOutputStream.writeInt(iArrM26696c.length);
                for (int i10 : iArrM26696c) {
                    objectOutputStream.writeInt(i10);
                }
                objectOutputStream.writeInt(iArrM26695b.length);
                for (int i11 : iArrM26695b) {
                    objectOutputStream.writeInt(i11);
                }
                Unit unit = Unit.f28062a;
                C7713c.m31849a(objectOutputStream, null);
                C7713c.m31849a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C7713c.m31849a(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final EnumC13090a m25726d(int value) {
        if (value == 0) {
            return EnumC13090a.EXPONENTIAL;
        }
        if (value == 1) {
            return EnumC13090a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to BackoffPolicy");
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final EnumC13136x m25727e(int value) {
        if (value == 0) {
            return EnumC13136x.NOT_REQUIRED;
        }
        if (value == 1) {
            return EnumC13136x.CONNECTED;
        }
        if (value == 2) {
            return EnumC13136x.UNMETERED;
        }
        if (value == 3) {
            return EnumC13136x.NOT_ROAMING;
        }
        if (value == 4) {
            return EnumC13136x.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && value == 5) {
            return EnumC13136x.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to NetworkType");
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final EnumC13101f0 m25728f(int value) {
        if (value == 0) {
            return EnumC13101f0.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (value == 1) {
            return EnumC13101f0.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to OutOfQuotaPolicy");
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final C13119o0.c m25729g(int value) {
        if (value == 0) {
            return C13119o0.c.ENQUEUED;
        }
        if (value == 1) {
            return C13119o0.c.RUNNING;
        }
        if (value == 2) {
            return C13119o0.c.SUCCEEDED;
        }
        if (value == 3) {
            return C13119o0.c.FAILED;
        }
        if (value == 4) {
            return C13119o0.c.BLOCKED;
        }
        if (value == 5) {
            return C13119o0.c.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + value + " to State");
    }

    /* JADX INFO: renamed from: h */
    public static final int m25730h(@NotNull EnumC13136x networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        int i10 = a.f22559c[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && networkType == EnumC13136x.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    /* JADX INFO: renamed from: i */
    public static final int m25731i(@NotNull EnumC13101f0 policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        int i10 = a.f22560d[policy.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final byte[] m25732j(@NotNull Set<C13096d.c> triggers) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                for (C13096d.c cVar : triggers) {
                    objectOutputStream.writeUTF(cVar.getUri().toString());
                    objectOutputStream.writeBoolean(cVar.getIsTriggeredForDescendants());
                }
                Unit unit = Unit.f28062a;
                C7713c.m31849a(objectOutputStream, null);
                C7713c.m31849a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C7713c.m31849a(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final int m25733k(@NotNull C13119o0.c state) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (a.f22557a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new C13944l();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public static final NetworkRequestCompat m25734l(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bytes.length == 0) {
            return new NetworkRequestCompat(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i10 = objectInputStream.readInt();
                int[] iArr = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr[i11] = objectInputStream.readInt();
                }
                int i12 = objectInputStream.readInt();
                int[] iArr2 = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr2[i13] = objectInputStream.readInt();
                }
                NetworkRequestCompat networkRequestCompatM26686b = C6128q.f23468a.m26686b(iArr2, iArr);
                C7713c.m31849a(objectInputStream, null);
                C7713c.m31849a(byteArrayInputStream, null);
                return networkRequestCompatM26686b;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(objectInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C7713c.m31849a(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }
}
