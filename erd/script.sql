-- sample.access_log definition

-- Drop table

-- DROP TABLE sample.access_log;

CREATE TABLE sample.access_log (
                                   access_log_uuid varchar(40) NOT NULL, -- 접근이력 고유id
                                   admin_uuid varchar(40) NOT NULL, -- 관리자고유id
                                   access_typ_cd varchar(20) NOT NULL, -- 접근 유형 코드(page_access, api_access)
                                   url varchar(100) NOT NULL, -- url
                                   http_method varchar(10) NULL, -- method
                                   params text NULL, -- params
                                   payload text NULL, -- 페이로드
                                   ip_addr varchar(20) NULL, -- ip주소
                                   user_agent varchar(2000) NULL, -- user_agent
                                   full_url varchar(2000) NOT NULL, -- 전체 url
                                   proc_typ_cd varchar(20) NULL, -- 처리구분코드( save:저장 search:조회 close:마감 excel_down:엑셀 pay_req : 결제요청 apply : 승인)
                                   menu_cd varchar(40) NOT NULL, -- 메뉴코드
                                   crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                   crtn_dttm timestamp NOT NULL, -- 생성일시
                                   modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                   modi_dttm timestamp NOT NULL, -- 변경일시
                                   CONSTRAINT access_log_admin_uuid_key UNIQUE (admin_uuid),
                                   CONSTRAINT access_log_pkey PRIMARY KEY (access_log_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.access_log.access_log_uuid IS '접근이력 고유id';
COMMENT ON COLUMN sample.access_log.admin_uuid IS '관리자고유id';
COMMENT ON COLUMN sample.access_log.access_typ_cd IS '접근 유형 코드(page_access, api_access)';
COMMENT ON COLUMN sample.access_log.url IS 'url';
COMMENT ON COLUMN sample.access_log.http_method IS 'method';
COMMENT ON COLUMN sample.access_log.params IS 'params';
COMMENT ON COLUMN sample.access_log.payload IS '페이로드';
COMMENT ON COLUMN sample.access_log.ip_addr IS 'ip주소';
COMMENT ON COLUMN sample.access_log.user_agent IS 'user_agent';
COMMENT ON COLUMN sample.access_log.full_url IS '전체 url';
COMMENT ON COLUMN sample.access_log.proc_typ_cd IS '처리구분코드( save:저장 search:조회 close:마감 excel_down:엑셀 pay_req : 결제요청 apply : 승인)';
COMMENT ON COLUMN sample.access_log.menu_cd IS '메뉴코드';
COMMENT ON COLUMN sample.access_log.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.access_log.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.access_log.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.access_log.modi_dttm IS '변경일시';


-- sample.admin_auth_grp_dtl definition

-- Drop table

-- DROP TABLE sample.admin_auth_grp_dtl;

CREATE TABLE sample.admin_auth_grp_dtl (
                                           admin_auth_uuid varchar(40) NOT NULL, -- 관리자권한고유id
                                           admin_auth_grp_uuid varchar(40) NOT NULL, -- 권한그룹관리고유id
                                           admin_auth_desc varchar(100) NULL, -- 관리자 권한 설명
                                           admin_auth_nm varchar(50) NULL, -- 관리자 권한 명
                                           del_yn varchar(2) DEFAULT 'n'::character varying NOT NULL, -- 삭제여부
                                           crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                           crtn_dttm timestamp NOT NULL, -- 생성일시
                                           modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                           modi_dttm timestamp NOT NULL, -- 변경일시
                                           CONSTRAINT admin_auth_grp_dtl_pkey PRIMARY KEY (admin_auth_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.admin_auth_grp_dtl.admin_auth_uuid IS '관리자권한고유id';
COMMENT ON COLUMN sample.admin_auth_grp_dtl.admin_auth_grp_uuid IS '권한그룹관리고유id';
COMMENT ON COLUMN sample.admin_auth_grp_dtl.admin_auth_desc IS '관리자 권한 설명';
COMMENT ON COLUMN sample.admin_auth_grp_dtl.admin_auth_nm IS '관리자 권한 명';
COMMENT ON COLUMN sample.admin_auth_grp_dtl.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.admin_auth_grp_dtl.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.admin_auth_grp_dtl.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.admin_auth_grp_dtl.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.admin_auth_grp_dtl.modi_dttm IS '변경일시';


-- sample.admin_auth_grp_mst definition

-- Drop table

-- DROP TABLE sample.admin_auth_grp_mst;

CREATE TABLE sample.admin_auth_grp_mst (
                                           admin_auth_grp_uuid varchar(40) NOT NULL, -- 권한그룹관리고유id
                                           admin_auth_grp_nm varchar(50) NULL, -- 관리자권한그룹명
                                           admin_auth_grp_desc varchar(100) NULL, -- 관리자권한그룹설명
                                           del_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 삭제여부
                                           crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                           crtn_dttm timestamp NOT NULL, -- 생성일시
                                           modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                           modi_dttm timestamp NOT NULL, -- 변경일시
                                           CONSTRAINT admin_auth_grp_mst_pkey PRIMARY KEY (admin_auth_grp_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.admin_auth_grp_mst.admin_auth_grp_uuid IS '권한그룹관리고유id';
COMMENT ON COLUMN sample.admin_auth_grp_mst.admin_auth_grp_nm IS '관리자권한그룹명';
COMMENT ON COLUMN sample.admin_auth_grp_mst.admin_auth_grp_desc IS '관리자권한그룹설명';
COMMENT ON COLUMN sample.admin_auth_grp_mst.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.admin_auth_grp_mst.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.admin_auth_grp_mst.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.admin_auth_grp_mst.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.admin_auth_grp_mst.modi_dttm IS '변경일시';


-- sample.admin_mst definition

-- Drop table

-- DROP TABLE sample.admin_mst;

CREATE TABLE sample.admin_mst (
                                  admin_uuid varchar(40) NOT NULL, -- 관리자고유id
                                  admin_login_id varchar(20) NULL, -- 관리자로그인id
                                  admin_pw varchar(100) NULL, -- 관리자비밀번호
                                  admin_nm varchar(1000) NULL, -- 관리자명
                                  mobile_num varchar(1000) NULL, -- 휴대폰번호
                                  email_reg_typ_cd varchar(20) NULL, -- 이메일등록구분코드(직접입력, 코드선택)
                                  email_id varchar(40) NULL, -- 이메일id
                                  email_addr_cd varchar(20) NULL, -- 이메일주소코드
                                  full_email_addr varchar(200) NULL, -- 전체이메일주소
                                  fa_auth_yn varchar(2) NULL, -- 2차인증여부
                                  fa_auth_typ_cd varchar(2) NULL, -- 2차인증구분코드
                                  last_login_dttm timestamp NULL, -- 마지막로그인일시
                                  last_pw_modi_dttm timestamp NULL, -- 마지막비밀번호변경일시
                                  pw_expr_dttm timestamp NULL, -- 비밀번호유효일시(3개월)
                                  admin_stat_cd varchar(2) NULL, -- 관리자상태코드
                                  admin_auth_grp_uuid varchar(40) NULL, -- 권한그룹관리고유id
                                  admin_auth_uuid varchar(40) NULL, -- 관리자권한고유id
                                  password_fail_cnt int4 DEFAULT 0 NULL, -- 비밀번호 실패 횟수
                                  del_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 삭제여부
                                  crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                  crtn_dttm timestamp NOT NULL, -- 생성일시
                                  modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                  modi_dttm timestamp NOT NULL, -- 변경일시
                                  CONSTRAINT admin_mst_pkey PRIMARY KEY (admin_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.admin_mst.admin_uuid IS '관리자고유id';
COMMENT ON COLUMN sample.admin_mst.admin_login_id IS '관리자로그인id';
COMMENT ON COLUMN sample.admin_mst.admin_pw IS '관리자비밀번호';
COMMENT ON COLUMN sample.admin_mst.admin_nm IS '관리자명';
COMMENT ON COLUMN sample.admin_mst.mobile_num IS '휴대폰번호';
COMMENT ON COLUMN sample.admin_mst.email_reg_typ_cd IS '이메일등록구분코드(직접입력, 코드선택)';
COMMENT ON COLUMN sample.admin_mst.email_id IS '이메일id';
COMMENT ON COLUMN sample.admin_mst.email_addr_cd IS '이메일주소코드';
COMMENT ON COLUMN sample.admin_mst.full_email_addr IS '전체이메일주소';
COMMENT ON COLUMN sample.admin_mst.fa_auth_yn IS '2차인증여부';
COMMENT ON COLUMN sample.admin_mst.fa_auth_typ_cd IS '2차인증구분코드';
COMMENT ON COLUMN sample.admin_mst.last_login_dttm IS '마지막로그인일시';
COMMENT ON COLUMN sample.admin_mst.last_pw_modi_dttm IS '마지막비밀번호변경일시';
COMMENT ON COLUMN sample.admin_mst.pw_expr_dttm IS '비밀번호유효일시(3개월)';
COMMENT ON COLUMN sample.admin_mst.admin_stat_cd IS '관리자상태코드';
COMMENT ON COLUMN sample.admin_mst.admin_auth_grp_uuid IS '권한그룹관리고유id';
COMMENT ON COLUMN sample.admin_mst.admin_auth_uuid IS '관리자권한고유id';
COMMENT ON COLUMN sample.admin_mst.password_fail_cnt IS '비밀번호 실패 횟수';
COMMENT ON COLUMN sample.admin_mst.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.admin_mst.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.admin_mst.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.admin_mst.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.admin_mst.modi_dttm IS '변경일시';


-- sample.auth_menu_mpp definition

-- Drop table

-- DROP TABLE sample.auth_menu_mpp;

CREATE TABLE sample.auth_menu_mpp (
                                      admin_auth_menu_mpp_uuid varchar(40) NOT NULL, -- 관리자권한메뉴매핑고유id
                                      admin_auth_uuid varchar(40) NOT NULL, -- 관리자권한고유id
                                      menu_uuid varchar(40) NOT NULL, -- 메뉴고유id
                                      view_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 노출여부
                                      srch_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 조회가능여부
                                      save_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 저장가능여부
                                      req_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 요청가능여부
                                      appr_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 결재가능여부(승인/반려)
                                      print_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 출력가능여부
                                      crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                      crtn_dttm timestamp NOT NULL, -- 생성일시
                                      modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                      modi_dttm timestamp NOT NULL, -- 변경일시
                                      CONSTRAINT auth_menu_mpp_pkey PRIMARY KEY (admin_auth_menu_mpp_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.auth_menu_mpp.admin_auth_menu_mpp_uuid IS '관리자권한메뉴매핑고유id';
COMMENT ON COLUMN sample.auth_menu_mpp.admin_auth_uuid IS '관리자권한고유id';
COMMENT ON COLUMN sample.auth_menu_mpp.menu_uuid IS '메뉴고유id';
COMMENT ON COLUMN sample.auth_menu_mpp.view_yn IS '노출여부';
COMMENT ON COLUMN sample.auth_menu_mpp.srch_yn IS '조회가능여부';
COMMENT ON COLUMN sample.auth_menu_mpp.save_yn IS '저장가능여부';
COMMENT ON COLUMN sample.auth_menu_mpp.req_yn IS '요청가능여부';
COMMENT ON COLUMN sample.auth_menu_mpp.appr_yn IS '결재가능여부(승인/반려)';
COMMENT ON COLUMN sample.auth_menu_mpp.print_yn IS '출력가능여부';
COMMENT ON COLUMN sample.auth_menu_mpp.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.auth_menu_mpp.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.auth_menu_mpp.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.auth_menu_mpp.modi_dttm IS '변경일시';


-- sample.batch_exect_log definition

-- Drop table

-- DROP TABLE sample.batch_exect_log;

CREATE TABLE sample.batch_exect_log (
                                        batch_exect_log_uuid varchar(40) NOT NULL, -- 배치실행이력고유id
                                        batch_mst_uuid varchar(40) NOT NULL, -- 배치마스터고유id
                                        batch_job_id varchar(20) NOT NULL, -- 배치jobid
                                        batch_exect_typ_cd varchar(10) NULL, -- 배치실행구분코드(자동/수동(재실행/재처리))
                                        batch_exec_argmnt varchar(200) NULL, -- 배치실행요청파라미터
                                        batch_stt_dttm varchar(14) NOT NULL, -- 배치 실행 시작 일시
                                        batch_stp_dttm varchar(14) NULL, -- 배치실행종료일시(yyyymmddhh24miss)
                                        batch_tgt_cnt numeric DEFAULT 0 NULL, -- 배치대상건수
                                        batch_s_cnt numeric DEFAULT 0 NULL,
                                        batch_f_cnt numeric DEFAULT 0 NULL,
                                        rslt_cd varchar(10) NULL, -- 결과코드
                                        rslt_msg varchar(100) NULL, -- 결과메시지
                                        crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                        crtn_dttm timestamp NOT NULL, -- 생성일시
                                        modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                        modi_dttm timestamp NOT NULL, -- 변경일시
                                        CONSTRAINT batch_exect_log_batch_mst_uuid_key UNIQUE (batch_mst_uuid),
                                        CONSTRAINT batch_exect_log_pkey PRIMARY KEY (batch_exect_log_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.batch_exect_log.batch_exect_log_uuid IS '배치실행이력고유id';
COMMENT ON COLUMN sample.batch_exect_log.batch_mst_uuid IS '배치마스터고유id';
COMMENT ON COLUMN sample.batch_exect_log.batch_job_id IS '배치jobid';
COMMENT ON COLUMN sample.batch_exect_log.batch_exect_typ_cd IS '배치실행구분코드(자동/수동(재실행/재처리))';
COMMENT ON COLUMN sample.batch_exect_log.batch_exec_argmnt IS '배치실행요청파라미터';
COMMENT ON COLUMN sample.batch_exect_log.batch_stt_dttm IS '배치 실행 시작 일시';
COMMENT ON COLUMN sample.batch_exect_log.batch_stp_dttm IS '배치실행종료일시(yyyymmddhh24miss)';
COMMENT ON COLUMN sample.batch_exect_log.batch_tgt_cnt IS '배치대상건수';
COMMENT ON COLUMN sample.batch_exect_log.rslt_cd IS '결과코드';
COMMENT ON COLUMN sample.batch_exect_log.rslt_msg IS '결과메시지';
COMMENT ON COLUMN sample.batch_exect_log.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.batch_exect_log.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.batch_exect_log.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.batch_exect_log.modi_dttm IS '변경일시';


-- sample.batch_mst definition

-- Drop table

-- DROP TABLE sample.batch_mst;

CREATE TABLE sample.batch_mst (
                                  batch_mst_uuid varchar(40) NOT NULL, -- 배치마스터고유id
                                  batch_job_id varchar(20) NOT NULL, -- 배치jobid
                                  batch_job_nm varchar(50) NOT NULL, -- 배치job명
                                  batch_job_desc varchar(200) NULL, -- 배치job설명
                                  batch_cycle varchar(10) NOT NULL, -- 배치주기(d:매일 w:매주 m:매달 h:시간 t:분 s:초)
                                  batch_exect_dttm varchar(14) NOT NULL, -- 배치실행일시(yyyymmddhh24miss)
                                  del_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 삭제여부
                                  crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                  crtn_dttm timestamp NOT NULL, -- 생성일시
                                  modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                  modi_dttm timestamp NOT NULL, -- 변경일시
                                  CONSTRAINT batch_mst_pkey PRIMARY KEY (batch_mst_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.batch_mst.batch_mst_uuid IS '배치마스터고유id';
COMMENT ON COLUMN sample.batch_mst.batch_job_id IS '배치jobid';
COMMENT ON COLUMN sample.batch_mst.batch_job_nm IS '배치job명';
COMMENT ON COLUMN sample.batch_mst.batch_job_desc IS '배치job설명';
COMMENT ON COLUMN sample.batch_mst.batch_cycle IS '배치주기(d:매일 w:매주 m:매달 h:시간 t:분 s:초)';
COMMENT ON COLUMN sample.batch_mst.batch_exect_dttm IS '배치실행일시(yyyymmddhh24miss)';
COMMENT ON COLUMN sample.batch_mst.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.batch_mst.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.batch_mst.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.batch_mst.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.batch_mst.modi_dttm IS '변경일시';


-- sample.board definition

-- Drop table

-- DROP TABLE sample.board;

CREATE TABLE sample.board (
                              board_uuid varchar(40) NOT NULL, -- 게시판고유id
                              board_ctgry_cd varchar(10) NOT NULL, -- 카테고리코드(00:공지사항)
                              view_typ_cd varchar(10) NOT NULL, -- 노출구분코드(00:전체)
                              board_status_typ_cd varchar(10) NULL, -- 게시물상태분류구분코드(0000:일반 9999:긴급)
                              stt_dt varchar(8) NULL, -- 적용시작일자
                              stt_tm varchar(6) DEFAULT '000000'::character varying NULL, -- 적용시작시간
                              stp_dt varchar(8) NULL, -- 적용종료일자
                              stp_tm varchar(6) DEFAULT '000000'::character varying NULL, -- 적용종료시간
                              title varchar(50) NULL, -- title
                              cntnt varchar(4000) NULL, -- 내용
                              view_yn varchar(2) DEFAULT 'y'::character varying NULL, -- 노출여부
                              del_yn varchar(2) DEFAULT 'y'::character varying NULL, -- 삭제여부
                              crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                              crtn_dttm timestamp NOT NULL, -- 생성일시
                              modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                              modi_dttm timestamp NOT NULL, -- 변경일시
                              CONSTRAINT board_pkey PRIMARY KEY (board_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.board.board_uuid IS '게시판고유id';
COMMENT ON COLUMN sample.board.board_ctgry_cd IS '카테고리코드(00:공지사항)';
COMMENT ON COLUMN sample.board.view_typ_cd IS '노출구분코드(00:전체)';
COMMENT ON COLUMN sample.board.board_status_typ_cd IS '게시물상태분류구분코드(0000:일반 9999:긴급)';
COMMENT ON COLUMN sample.board.stt_dt IS '적용시작일자';
COMMENT ON COLUMN sample.board.stt_tm IS '적용시작시간';
COMMENT ON COLUMN sample.board.stp_dt IS '적용종료일자';
COMMENT ON COLUMN sample.board.stp_tm IS '적용종료시간';
COMMENT ON COLUMN sample.board.title IS 'title';
COMMENT ON COLUMN sample.board.cntnt IS '내용';
COMMENT ON COLUMN sample.board.view_yn IS '노출여부';
COMMENT ON COLUMN sample.board.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.board.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.board.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.board.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.board.modi_dttm IS '변경일시';


-- sample.comm_cd_dtl definition

-- Drop table

-- DROP TABLE sample.comm_cd_dtl;

CREATE TABLE sample.comm_cd_dtl (
                                    comm_cd_dtl_uuid varchar(40) NOT NULL, -- 공통코드상세고유id
                                    comm_cd_grp_uuid varchar(40) NOT NULL, -- 공통코드그룹고유id
                                    comm_cd varchar(30) NOT NULL, -- 공통코드
                                    comm_cd_nm varchar(100) NULL, -- 공통코드명
                                    comm_cd_desc varchar(200) NULL, -- 공통코드설명
                                    ref01 varchar(20) NULL, -- 예비코드01
                                    ref02 varchar(20) NULL, -- 예비코드02
                                    ref03 varchar(20) NULL, -- 예비코드03
                                    ref04 varchar(20) NULL, -- 예비코드04
                                    ref05 varchar(20) NULL, -- 예비코드05
                                    ref06 varchar(20) NULL, -- 예비코드06
                                    ref07 varchar(20) NULL, -- 예비코드07
                                    ref08 varchar(20) NULL, -- 예비코드08
                                    ref09 varchar(20) NULL, -- 예비코드09
                                    ref10 varchar(20) NULL, -- 예비코드10
                                    sort_seq numeric DEFAULT 1 NULL, -- 정렬순서
                                    del_yn varchar(2) DEFAULT 'y'::character varying NULL, -- 삭제여부
                                    crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                    crtn_dttm timestamp NOT NULL, -- 생성일시
                                    modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                    modi_dttm timestamp NOT NULL, -- 변경일시
                                    CONSTRAINT comm_cd_dtl_pkey PRIMARY KEY (comm_cd_dtl_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.comm_cd_dtl.comm_cd_dtl_uuid IS '공통코드상세고유id';
COMMENT ON COLUMN sample.comm_cd_dtl.comm_cd_grp_uuid IS '공통코드그룹고유id';
COMMENT ON COLUMN sample.comm_cd_dtl.comm_cd IS '공통코드';
COMMENT ON COLUMN sample.comm_cd_dtl.comm_cd_nm IS '공통코드명';
COMMENT ON COLUMN sample.comm_cd_dtl.comm_cd_desc IS '공통코드설명';
COMMENT ON COLUMN sample.comm_cd_dtl.ref01 IS '예비코드01';
COMMENT ON COLUMN sample.comm_cd_dtl.ref02 IS '예비코드02';
COMMENT ON COLUMN sample.comm_cd_dtl.ref03 IS '예비코드03';
COMMENT ON COLUMN sample.comm_cd_dtl.ref04 IS '예비코드04';
COMMENT ON COLUMN sample.comm_cd_dtl.ref05 IS '예비코드05';
COMMENT ON COLUMN sample.comm_cd_dtl.ref06 IS '예비코드06';
COMMENT ON COLUMN sample.comm_cd_dtl.ref07 IS '예비코드07';
COMMENT ON COLUMN sample.comm_cd_dtl.ref08 IS '예비코드08';
COMMENT ON COLUMN sample.comm_cd_dtl.ref09 IS '예비코드09';
COMMENT ON COLUMN sample.comm_cd_dtl.ref10 IS '예비코드10';
COMMENT ON COLUMN sample.comm_cd_dtl.sort_seq IS '정렬순서';
COMMENT ON COLUMN sample.comm_cd_dtl.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.comm_cd_dtl.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.comm_cd_dtl.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.comm_cd_dtl.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.comm_cd_dtl.modi_dttm IS '변경일시';


-- sample.comm_cd_mst definition

-- Drop table

-- DROP TABLE sample.comm_cd_mst;

CREATE TABLE sample.comm_cd_mst (
                                    comm_cd_grp_uuid varchar(40) NOT NULL, -- 공통코드그룹고유id
                                    comm_cd_grp_id varchar(20) NOT NULL, -- 공통코드그룹id
                                    comm_cd_grp_nm varchar(100) NULL, -- 공통코드그룹명
                                    comm_cd_grp_desc varchar(200) NULL, -- 공통코드그룹설명
                                    ref01 varchar(20) NULL, -- 예비코드01
                                    ref02 varchar(20) NULL, -- 예비코드02
                                    ref03 varchar(20) NULL, -- 예비코드03
                                    ref04 varchar(20) NULL, -- 예비코드04
                                    ref05 varchar(20) NULL, -- 예비코드05
                                    ref06 varchar(20) NULL, -- 예비코드06
                                    ref07 varchar(20) NULL, -- 예비코드07
                                    ref08 varchar(20) NULL, -- 예비코드08
                                    ref09 varchar(20) NULL, -- 예비코드09
                                    ref10 varchar(20) NULL, -- 예비코드10
                                    sort_seq numeric DEFAULT 1 NULL, -- 정렬순서
                                    del_yn varchar(2) DEFAULT 'y'::character varying NULL, -- 삭제여부
                                    crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                    crtn_dttm timestamp NOT NULL, -- 생성일시
                                    modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                    modi_dttm timestamp NOT NULL, -- 변경일시
                                    CONSTRAINT comm_cd_mst_comm_cd_grp_id_key UNIQUE (comm_cd_grp_id),
                                    CONSTRAINT comm_cd_mst_pkey PRIMARY KEY (comm_cd_grp_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.comm_cd_mst.comm_cd_grp_uuid IS '공통코드그룹고유id';
COMMENT ON COLUMN sample.comm_cd_mst.comm_cd_grp_id IS '공통코드그룹id';
COMMENT ON COLUMN sample.comm_cd_mst.comm_cd_grp_nm IS '공통코드그룹명';
COMMENT ON COLUMN sample.comm_cd_mst.comm_cd_grp_desc IS '공통코드그룹설명';
COMMENT ON COLUMN sample.comm_cd_mst.ref01 IS '예비코드01';
COMMENT ON COLUMN sample.comm_cd_mst.ref02 IS '예비코드02';
COMMENT ON COLUMN sample.comm_cd_mst.ref03 IS '예비코드03';
COMMENT ON COLUMN sample.comm_cd_mst.ref04 IS '예비코드04';
COMMENT ON COLUMN sample.comm_cd_mst.ref05 IS '예비코드05';
COMMENT ON COLUMN sample.comm_cd_mst.ref06 IS '예비코드06';
COMMENT ON COLUMN sample.comm_cd_mst.ref07 IS '예비코드07';
COMMENT ON COLUMN sample.comm_cd_mst.ref08 IS '예비코드08';
COMMENT ON COLUMN sample.comm_cd_mst.ref09 IS '예비코드09';
COMMENT ON COLUMN sample.comm_cd_mst.ref10 IS '예비코드10';
COMMENT ON COLUMN sample.comm_cd_mst.sort_seq IS '정렬순서';
COMMENT ON COLUMN sample.comm_cd_mst.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.comm_cd_mst.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.comm_cd_mst.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.comm_cd_mst.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.comm_cd_mst.modi_dttm IS '변경일시';


-- sample.file_mst definition

-- Drop table

-- DROP TABLE sample.file_mst;

CREATE TABLE sample.file_mst (
                                 file_uuid varchar(40) NOT NULL, -- 첨부파일고유id ( file_mst.file_uuid )¶
                                 file_nm varchar(50) NOT NULL, -- 첨부파일명
                                 file_path varchar(100) NULL, -- 파일경로
                                 file_path_url varchar(100) NULL, -- 파일경로url
                                 view_file_nm varchar(50) NULL, -- 노출파일명
                                 file_size varchar(20) NULL, -- 첨부파일크기
                                 combine_uuid varchar(40) NULL, -- 연결고유id
                                 sort_seq numeric DEFAULT 1 NULL, -- 정렬순서
                                 del_yn varchar(2) DEFAULT 'y'::character varying NULL, -- 삭제여부
                                 atchmfl_cnnc_uuid varchar(40) NULL,
                                 login_view_yn varchar(2) NULL,
                                 crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                 crtn_dttm timestamp NOT NULL, -- 생성일시
                                 modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                 modi_dttm timestamp NOT NULL, -- 변경일시
                                 CONSTRAINT file_mst_pkey PRIMARY KEY (file_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.file_mst.file_uuid IS '첨부파일고유id ( file_mst.file_uuid )
';
COMMENT ON COLUMN sample.file_mst.file_nm IS '첨부파일명';
COMMENT ON COLUMN sample.file_mst.file_path IS '파일경로';
COMMENT ON COLUMN sample.file_mst.file_path_url IS '파일경로url';
COMMENT ON COLUMN sample.file_mst.view_file_nm IS '노출파일명';
COMMENT ON COLUMN sample.file_mst.file_size IS '첨부파일크기';
COMMENT ON COLUMN sample.file_mst.combine_uuid IS '연결고유id';
COMMENT ON COLUMN sample.file_mst.sort_seq IS '정렬순서';
COMMENT ON COLUMN sample.file_mst.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.file_mst.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.file_mst.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.file_mst.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.file_mst.modi_dttm IS '변경일시';


-- sample.locale_message_mst definition

-- Drop table

-- DROP TABLE sample.locale_message_mst;

CREATE TABLE sample.locale_message_mst (
                                           locale_msg_mst_uuid varchar(40) NOT NULL, -- 지역메시지마스터고유ID
                                           msg_cd varchar(20) NOT NULL, -- 메시지코드
                                           msg_ko varchar(200) NULL, -- 메시지한국어
                                           msg_en varchar(200) NULL, -- 메시지영어
                                           crtr_uuid varchar(40) NOT NULL, -- 생성자고유ID
                                           crtn_dttm timestamp NOT NULL, -- 생성일시
                                           modr_uuid varchar(40) NOT NULL, -- 변경자고유ID
                                           modi_dttm timestamp NOT NULL, -- 변경일시
                                           CONSTRAINT locale_message_mst_pkey PRIMARY KEY (locale_msg_mst_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.locale_message_mst.locale_msg_mst_uuid IS '지역메시지마스터고유ID';
COMMENT ON COLUMN sample.locale_message_mst.msg_cd IS '메시지코드';
COMMENT ON COLUMN sample.locale_message_mst.msg_ko IS '메시지한국어';
COMMENT ON COLUMN sample.locale_message_mst.msg_en IS '메시지영어';
COMMENT ON COLUMN sample.locale_message_mst.crtr_uuid IS '생성자고유ID';
COMMENT ON COLUMN sample.locale_message_mst.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.locale_message_mst.modr_uuid IS '변경자고유ID';
COMMENT ON COLUMN sample.locale_message_mst.modi_dttm IS '변경일시';


-- sample.login_log definition

-- Drop table

-- DROP TABLE sample.login_log;

CREATE TABLE sample.login_log (
                                  login_log_uuid varchar(40) NOT NULL, -- 로그인이력고유id
                                  admin_login_id varchar(20) NULL, -- 관리자로그인id
                                  client_ip varchar(20) NULL, -- client ip주소
                                  user_agent varchar(2000) NULL, -- user_agent
                                  rslt_cd varchar(10) NOT NULL, -- 결과코드
                                  rslt_msg varchar(100) NOT NULL, -- 결과메시지
                                  crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                  crtn_dttm timestamp NOT NULL, -- 생성일시
                                  modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                  modi_dttm timestamp NOT NULL, -- 변경일시
                                  CONSTRAINT login_log_pkey PRIMARY KEY (login_log_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.login_log.login_log_uuid IS '로그인이력고유id';
COMMENT ON COLUMN sample.login_log.admin_login_id IS '관리자로그인id';
COMMENT ON COLUMN sample.login_log.client_ip IS 'client ip주소';
COMMENT ON COLUMN sample.login_log.user_agent IS 'user_agent';
COMMENT ON COLUMN sample.login_log.rslt_cd IS '결과코드';
COMMENT ON COLUMN sample.login_log.rslt_msg IS '결과메시지';
COMMENT ON COLUMN sample.login_log.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.login_log.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.login_log.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.login_log.modi_dttm IS '변경일시';


-- sample.menu_mst definition

-- Drop table

-- DROP TABLE sample.menu_mst;

CREATE TABLE sample.menu_mst (
                                 menu_uuid varchar(40) NOT NULL, -- 메뉴고유id
                                 menu_cd varchar(40) NOT NULL, -- 메뉴코드
                                 menu_nm varchar(50) NOT NULL, -- 메뉴명
                                 menu_desc varchar(1000) NULL, -- 메뉴설명
                                 menu_icon_img_path varchar(50) NULL, -- 메뉴아이콘이미지경로
                                 menu_url varchar(200) NULL, -- 메뉴url
                                 menu_dept numeric DEFAULT 1 NULL, -- 메뉴깊이
                                 upper_menu_uuid varchar(40) NULL, -- 상위메뉴고유id
                                 upper_menu_cd varchar(20) NULL, -- 상위메뉴코드
                                 sort_seq numeric NOT NULL, -- 정렬순서
                                 view_yn varchar(2) NULL, -- 노출여부
                                 del_yn varchar(2) DEFAULT 'n'::character varying NULL, -- 삭제여부
                                 crtr_uuid varchar(40) NOT NULL, -- 생성자고유id
                                 crtn_dttm timestamp NOT NULL, -- 생성일시
                                 modr_uuid varchar(40) NOT NULL, -- 변경자고유id
                                 modi_dttm timestamp NOT NULL, -- 변경일시
                                 CONSTRAINT menu_mst_pkey PRIMARY KEY (menu_uuid)
);

-- Column comments

COMMENT ON COLUMN sample.menu_mst.menu_uuid IS '메뉴고유id';
COMMENT ON COLUMN sample.menu_mst.menu_cd IS '메뉴코드';
COMMENT ON COLUMN sample.menu_mst.menu_nm IS '메뉴명';
COMMENT ON COLUMN sample.menu_mst.menu_desc IS '메뉴설명';
COMMENT ON COLUMN sample.menu_mst.menu_icon_img_path IS '메뉴아이콘이미지경로';
COMMENT ON COLUMN sample.menu_mst.menu_url IS '메뉴url';
COMMENT ON COLUMN sample.menu_mst.menu_dept IS '메뉴깊이';
COMMENT ON COLUMN sample.menu_mst.upper_menu_uuid IS '상위메뉴고유id';
COMMENT ON COLUMN sample.menu_mst.upper_menu_cd IS '상위메뉴코드';
COMMENT ON COLUMN sample.menu_mst.sort_seq IS '정렬순서';
COMMENT ON COLUMN sample.menu_mst.view_yn IS '노출여부';
COMMENT ON COLUMN sample.menu_mst.del_yn IS '삭제여부';
COMMENT ON COLUMN sample.menu_mst.crtr_uuid IS '생성자고유id';
COMMENT ON COLUMN sample.menu_mst.crtn_dttm IS '생성일시';
COMMENT ON COLUMN sample.menu_mst.modr_uuid IS '변경자고유id';
COMMENT ON COLUMN sample.menu_mst.modi_dttm IS '변경일시';