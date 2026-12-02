package p569xo;

import p509vo.IdConfig;
import p638kotlin.Metadata;
import sn.InterfaceC11063w0;

/* JADX INFO: renamed from: xo.v */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lvo/d3$e;", "Lsn/w0$c;", "b", "(Lvo/d3$e;)Lsn/w0$c;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12907v {

    /* JADX INFO: renamed from: xo.v$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47406a;

        static {
            int[] iArr = new int[IdConfig.e.values().length];
            try {
                iArr[IdConfig.e.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdConfig.e.FrontOrBack.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f47406a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC11063w0.c m49430b(IdConfig.e eVar) {
        int i10 = a.f47406a[eVar.ordinal()];
        if (i10 != 1 && i10 != 2) {
            return InterfaceC11063w0.c.Back;
        }
        return InterfaceC11063w0.c.Front;
    }
}
