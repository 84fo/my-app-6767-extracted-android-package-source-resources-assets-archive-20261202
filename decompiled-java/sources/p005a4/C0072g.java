package p005a4;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p024b4.C1110b;

/* JADX INFO: renamed from: a4.g */
/* JADX INFO: loaded from: classes.dex */
public class C0072g {

    /* JADX INFO: renamed from: a4.g$a */
    public static class a implements c {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final ByteBuffer f150a;

        public a(@NonNull ByteBuffer byteBuffer) {
            this.f150a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // p005a4.C0072g.c
        /* JADX INFO: renamed from: a */
        public int mo164a() {
            return this.f150a.getInt();
        }

        @Override // p005a4.C0072g.c
        /* JADX INFO: renamed from: b */
        public void mo165b(int i10) {
            ByteBuffer byteBuffer = this.f150a;
            byteBuffer.position(byteBuffer.position() + i10);
        }

        @Override // p005a4.C0072g.c
        /* JADX INFO: renamed from: c */
        public long mo166c() {
            return C0072g.m162c(this.f150a.getInt());
        }

        @Override // p005a4.C0072g.c
        public long getPosition() {
            return this.f150a.position();
        }

        @Override // p005a4.C0072g.c
        public int readUnsignedShort() {
            return C0072g.m163d(this.f150a.getShort());
        }
    }

    /* JADX INFO: renamed from: a4.g$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final long f151a;

        /* JADX INFO: renamed from: b */
        public final long f152b;

        public b(long j10, long j11) {
            this.f151a = j10;
            this.f152b = j11;
        }

        /* JADX INFO: renamed from: a */
        public long m167a() {
            return this.f151a;
        }
    }

    /* JADX INFO: renamed from: a4.g$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        int mo164a();

        /* JADX INFO: renamed from: b */
        void mo165b(int i10);

        /* JADX INFO: renamed from: c */
        long mo166c();

        long getPosition();

        int readUnsignedShort();
    }

    /* JADX INFO: renamed from: a */
    public static b m160a(c cVar) throws IOException {
        long jMo166c;
        cVar.mo165b(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.mo165b(6);
        int i10 = 0;
        while (true) {
            if (i10 >= unsignedShort) {
                jMo166c = -1;
                break;
            }
            int iMo164a = cVar.mo164a();
            cVar.mo165b(4);
            jMo166c = cVar.mo166c();
            cVar.mo165b(4);
            if (1835365473 == iMo164a) {
                break;
            }
            i10++;
        }
        if (jMo166c != -1) {
            cVar.mo165b((int) (jMo166c - cVar.getPosition()));
            cVar.mo165b(12);
            long jMo166c2 = cVar.mo166c();
            for (int i11 = 0; i11 < jMo166c2; i11++) {
                int iMo164a2 = cVar.mo164a();
                long jMo166c3 = cVar.mo166c();
                long jMo166c4 = cVar.mo166c();
                if (1164798569 == iMo164a2 || 1701669481 == iMo164a2) {
                    return new b(jMo166c3 + jMo166c, jMo166c4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX INFO: renamed from: b */
    public static C1110b m161b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) m160a(new a(byteBufferDuplicate)).m167a());
        return C1110b.m6292h(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: c */
    public static long m162c(int i10) {
        return ((long) i10) & 4294967295L;
    }

    /* JADX INFO: renamed from: d */
    public static int m163d(short s8) {
        return s8 & 65535;
    }
}
