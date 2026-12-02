package sn;

import com.withpersona.sdk2.inquiry.tracking.model.CameraInfoEventData;
import com.withpersona.sdk2.inquiry.tracking.model.CameraSize;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.w */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lsn/v;", "Lcom/withpersona/sdk2/inquiry/tracking/model/CameraInfoEventData;", "a", "(Lsn/v;)Lcom/withpersona/sdk2/inquiry/tracking/model/CameraInfoEventData;", "camera_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11062w {

    /* JADX INFO: renamed from: sn.w$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40964a;

        static {
            int[] iArr = new int[C11060v.b.values().length];
            try {
                iArr[C11060v.b.User.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C11060v.b.Environment.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C11060v.b.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40964a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final CameraInfoEventData m43560a(@NotNull C11060v c11060v) {
        String str;
        Intrinsics.checkNotNullParameter(c11060v, "<this>");
        int i10 = a.f40964a[c11060v.getFacingMode().ordinal()];
        if (i10 == 1) {
            str = "Front";
        } else if (i10 == 2) {
            str = "Back";
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            str = "Unspecified";
        }
        return new CameraInfoEventData(c11060v.getLabel(), str, new CameraSize(Integer.valueOf(c11060v.getSize().getWidth()), Integer.valueOf(c11060v.getSize().getHeight())), Double.valueOf(c11060v.getFrameRate()), Double.valueOf(c11060v.m43551a()), null, null, 96, null);
    }
}
