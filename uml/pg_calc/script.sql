


PROMPT CREATE TABLE ssgpay_adjt.tb_pay_target#
CREATE TABLE ssgpay_adjt.tb_pay_target# (
                                            pay_target_id          VARCHAR2(40)  NOT NULL,
                                            tx_seq                 VARCHAR2(20)  NULL,
                                            tran_target_id         VARCHAR2(40)  NULL,
                                            stl_type               VARCHAR2(20)  NULL,
                                            tax_no                 VARCHAR2(20)  NULL,
                                            cal_date               VARCHAR2(8)   NOT NULL,
                                            cal_cid                VARCHAR2(12)  NOT NULL,
                                            svc_gubn_bv            NUMBER(3,0)   NOT NULL,
                                            cal_period_cd          VARCHAR2(3)   NOT NULL,
                                            money_pay_req_cd       VARCHAR2(2)   NULL,
                                            bank_cd                VARCHAR2(3)   NULL,
                                            bank_account           RAW(2000)     NULL,
                                            hold_ins_yn            VARCHAR2(1)   DEFAULT 'N' NULL,
                                            org_pay_amt            NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            org_pay_fee_amt        NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            org_pay_vat_amt        NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            cal_pay_amt            NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            cal_pay_fee_amt        NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            cal_pay_vat_amt        NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            setoff_pay_amt         NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            setoff_pay_fee_amt     NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            setoff_pay_vat_amt     NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            ez_setoff_pay_amt      NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            acc_setoff_pay_amt     NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            hold_pay_amt           NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            hold_pay_fee_amt       NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            hold_pay_vat_amt       NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            hold_clear_pay_amt     NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            hold_clear_pay_fee_amt NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            hold_clear_pay_vat_amt NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            pay_target_amt         NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            pay_amt                NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                            pay_sch_date           VARCHAR2(8)   NULL,
                                            pay_finish_date        VARCHAR2(8)   NULL,
                                            pay_order_yn           VARCHAR2(1)   DEFAULT 'N' NULL,
                                            pay_order_sts_cd       VARCHAR2(8)   DEFAULT '0' NOT NULL,
                                            error_cd               VARCHAR2(8)   NULL,
                                            hold_yn                VARCHAR2(1)   DEFAULT 'N' NULL,
                                            hold_date              DATE          NULL,
                                            hold_reason            VARCHAR2(500) NULL,
                                            hold_clear_date        DATE          NULL,
                                            item_hold_yn           VARCHAR2(1)   DEFAULT 'N' NOT NULL,
                                            tr_date                VARCHAR2(8)   NULL,
                                            seq                    NUMBER(6,0)   NULL,
                                            org_bank               VARCHAR2(3)   NULL,
                                            org_cd                 VARCHAR2(10)  NULL,
                                            pay_proc_date          VARCHAR2(8)   NULL,
                                            pay_confirm_date       VARCHAR2(8)   NULL,
                                            cl_status              VARCHAR2(12)  DEFAULT '10' NULL,
                                            cal_journal_no         VARCHAR2(20)  NULL,
                                            pay_journal_no         VARCHAR2(20)  NULL,
                                            etc                    VARCHAR2(500) NULL,
                                            del_yn                 VARCHAR2(1)   DEFAULT 'N' NULL,
                                            inptr_id               VARCHAR2(20)  NOT NULL,
                                            inpt_dt                DATE          NOT NULL,
                                            modr_id                VARCHAR2(20)  NULL,
                                            mod_dt                 DATE          NULL,
                                            error_msg              VARCHAR2(500) NULL,
                                            pre_pay_target_id      VARCHAR2(40)  NULL,
                                            cust_no                VARCHAR2(8)   NULL,
                                            approval_id            VARCHAR2(20)  NULL,
                                            approval_dt            DATE          NULL,
                                            approval_yn            VARCHAR2(20)  DEFAULT 'N' NULL,
                                            pay_sch_time           VARCHAR2(6)   NULL,
                                            cal_journal_dd         VARCHAR2(8)   NULL,
                                            pay_journal_dd         VARCHAR2(8)   NULL
)
    STORAGE (
    NEXT       1024 K
  )
/

COMMENT ON TABLE ssgpay_adjt.tb_pay_target# IS '지불집계';

COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_target_id IS '거래마감일련번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.tx_seq IS '지불집계ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.tran_target_id IS '상계ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.stl_type IS '결제유형(신용카드/계좌결제/무통장입금/포인트전환/지류전환 등)';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.tax_no IS '세금계산서NO';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cal_date IS '정산확정일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cal_cid IS '정산처ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.svc_gubn_bv IS '서비스구분비트(1:SSG MONEY 2:간편결제 4:위쳇페이 8:계좌결제 16:POSA)';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cal_period_cd IS '정산주기코드';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.money_pay_req_cd IS 'SSG MONEY수수료상계여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.bank_cd IS '정산은행코드';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.bank_account IS '정산계좌번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_ins_yn IS '보류해제로입력된데이터여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.org_pay_amt IS '원본대금정산금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.org_pay_fee_amt IS '원본수수료정산금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.org_pay_vat_amt IS '원본수수료VAT정산금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cal_pay_amt IS '대금정산금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cal_pay_fee_amt IS '수수료정산금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cal_pay_vat_amt IS '수수료VAT정산금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.setoff_pay_amt IS '대금상계금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.setoff_pay_fee_amt IS '수수료상계금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.setoff_pay_vat_amt IS '수수료VAT상계금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.ez_setoff_pay_amt IS '간편결제상계금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.acc_setoff_pay_amt IS '계좌결제상계금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_pay_amt IS '대금정산보류금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_pay_fee_amt IS '수수료정산보류금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_pay_vat_amt IS '수수료VAT정산보류금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_clear_pay_amt IS '대금정산보류해제금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_clear_pay_fee_amt IS '수수료정산보류해제금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_clear_pay_vat_amt IS '수수료VAT정산보류해제금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_target_amt IS '지불확정금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_amt IS '지불금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_sch_date IS '지불예정일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_finish_date IS '지불완료일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_order_yn IS '지불지시여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_order_sts_cd IS '지불지시상태코드';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.error_cd IS '오류코드';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_yn IS '보류처리여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_date IS '보류처리일시';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_reason IS '보류사유';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.hold_clear_date IS '보류해제일시';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.item_hold_yn IS '건별보류여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.tr_date IS '요청일자(SSG_EZPAY.TB_BANK_TRAN#-KIBNET이체요청 )';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.seq IS '일련번호(SSG_EZPAY.TB_BANK_TRAN#-KIBNET이체요청 )';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.org_bank IS '가입자은행(SSG_EZPAY.TB_BANK_TRAN#-KIBNET이체요청 )';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.org_cd IS '기관코드(SSG_EZPAY.TB_BANK_TRAN#-KIBNET이체요청 )';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_proc_date IS '지불처리일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_confirm_date IS '확정일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cl_status IS '마감상태';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cal_journal_no IS '정산분개장번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_journal_no IS '지불분개장번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.etc IS '단수조정 사유';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.del_yn IS '삭제여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.inptr_id IS '입력자ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.inpt_dt IS '입력일시';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.modr_id IS '수정자ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.mod_dt IS '수정일시';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.error_msg IS '에러메세지';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pre_pay_target_id IS '이전거래마감번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.approval_id IS '승인자 ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.approval_dt IS '승인자 일시 ';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.approval_yn IS '승인여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_sch_time IS '지불 예정시간';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.cal_journal_dd IS '거래마감회계일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_target#.pay_journal_dd IS '지불마감회계일자';

PROMPT CREATE TABLE ssgpay_adjt.tb_pay_hold
CREATE TABLE ssgpay_adjt.tb_pay_hold (
                                         pay_hold_id       VARCHAR2(20)  NOT NULL,
                                         pay_target_id     VARCHAR2(40)  NOT NULL,
                                         tx_seq            VARCHAR2(20)  NOT NULL,
                                         cal_date          VARCHAR2(8)   NOT NULL,
                                         cal_cid           VARCHAR2(12)  NOT NULL,
                                         svc_gubn_bv       NUMBER(3,0)   NOT NULL,
                                         cal_period_cd     VARCHAR2(3)   NOT NULL,
                                         mchh_send_uniq_no VARCHAR2(20)  NOT NULL,
                                         auth_no           VARCHAR2(12)  NOT NULL,
                                         hold_pay_amt      NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                         hold_pay_fee_amt  NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                         hold_pay_vat_amt  NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                         pay_amt           NUMBER(22,2)  DEFAULT 0 NOT NULL,
                                         pay_sch_date      VARCHAR2(8)   NOT NULL,
                                         pay_finish_date   VARCHAR2(8)   NULL,
                                         pay_order_yn      VARCHAR2(1)   DEFAULT 'N' NULL,
                                         pay_order_sts_cd  VARCHAR2(1)   NULL,
                                         error_cd          VARCHAR2(8)   NULL,
                                         hold_yn           VARCHAR2(1)   NOT NULL,
                                         hold_date         DATE          NULL,
                                         hold_reason       VARCHAR2(500) NULL,
                                         hold_clear_date   DATE          NULL,
                                         tr_date           VARCHAR2(8)   NULL,
                                         seq               NUMBER(6,0)   NULL,
                                         org_bank          VARCHAR2(3)   NULL,
                                         org_cd            VARCHAR2(10)  NULL,
                                         inptr_id          VARCHAR2(20)  NOT NULL,
                                         inpt_dt           DATE          NOT NULL,
                                         modr_id           VARCHAR2(20)  NULL,
                                         mod_dt            DATE          NULL
)
    STORAGE (
    NEXT       1024 K
  )
/

COMMENT ON TABLE ssgpay_adjt.tb_pay_hold IS '지불 건별보류';

COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.pay_hold_id IS '지불 건별보류ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.pay_target_id IS '지불집계ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.tx_seq IS '거래마감일련번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.cal_date IS '정산확정일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.cal_cid IS '정산처ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.svc_gubn_bv IS '서비스구분비트(1:SSG MONEY 2:간편결제 4:위쳇페이 8:계좌결제 16:POSA)';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.cal_period_cd IS '정산주기코드';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.mchh_send_uniq_no IS 'TR_INFO# 전송거래 고유번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.auth_no IS 'TR_INFO# 승인번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.hold_pay_amt IS '보류금액 정산';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.hold_pay_fee_amt IS '보류금액 수수료';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.hold_pay_vat_amt IS '보류금액 VAT';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.pay_amt IS '지불금액';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.pay_sch_date IS '지불예정일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.pay_finish_date IS '지불완료일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.pay_order_yn IS '지불지시여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.pay_order_sts_cd IS '지불지시상태코드';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.error_cd IS '오류코드';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.hold_yn IS '보류처리여부';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.hold_date IS '보류처리일시';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.hold_reason IS '보류사유';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.hold_clear_date IS '보류해제일시';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.tr_date IS '요청일자';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.seq IS '일련번호';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.org_bank IS '가입자은행';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.org_cd IS '기관코드';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.inptr_id IS '입력자ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.inpt_dt IS '입력일시';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.modr_id IS '수정자ID';
COMMENT ON COLUMN ssgpay_adjt.tb_pay_hold.mod_dt IS '수정일시';