
/* drop tables */

drop table if exists access_log;
drop table if exists auth_menu_mpp;
drop table if exists admin_auth_grp_dtl;
drop table if exists admin_auth_grp_mst;
drop table if exists admin_mst;
drop table if exists batch_exect_log;
drop table if exists batch_mst;
drop table if exists board;
drop table if exists comm_cd_dtl;
drop table if exists comm_cd_mst;
drop table if exists file_mst;
drop table if exists locale_message_mst;
drop table if exists login_log;
drop table if exists menu_mst;




/* create tables */

create table access_log
(
    -- 접근이력 고유id
    access_log_uuid varchar(40) not null unique,
    -- 관리자고유id
    admin_uuid varchar(40) not null unique,
    -- 접근 유형 코드(page_access, api_access)
    access_typ_cd varchar(20) not null,
    -- url
    url varchar(100) not null,
    -- method
    http_method varchar(10),
    -- params
    params text,
    -- 페이로드
    payload text,
    -- ip주소
    ip_addr varchar(20),
    -- user_agent
    user_agent varchar(2000),
    -- 전체 url
    full_url varchar(2000) not null,
    -- 처리구분코드( save:저장 search:조회 close:마감 excel_down:엑셀 pay_req : 결제요청 apply : 승인)
    proc_typ_cd varchar(20),
    -- 메뉴코드
    menu_cd varchar(40) not null,
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (access_log_uuid)
) without oids;


create table admin_auth_grp_dtl
(
    -- 관리자권한고유id
    admin_auth_uuid varchar(40) not null,
    -- 권한그룹관리고유id
    admin_auth_grp_uuid varchar(40) not null,
    -- 관리자 권한 설명
    admin_auth_desc varchar(100),
    -- 관리자 권한 명
    admin_auth_nm varchar(50),
    -- 삭제여부
    del_yn varchar(2) default 'n' not null,
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (admin_auth_uuid)
) without oids;


create table admin_auth_grp_mst
(
    -- 권한그룹관리고유id
    admin_auth_grp_uuid varchar(40) not null,
    -- 관리자권한그룹명
    admin_auth_grp_nm varchar(50),
    -- 관리자권한그룹설명
    admin_auth_grp_desc varchar(100),
    -- 삭제여부
    del_yn varchar(2) default 'n',
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (admin_auth_grp_uuid)
) without oids;


create table admin_mst
(
    -- 관리자고유id
    admin_uuid varchar(40) not null unique,
    -- 관리자로그인id
    admin_login_id varchar(20),
    -- 관리자비밀번호
    admin_pw varchar(100),
    -- 관리자명
    admin_nm varchar(1000),
    -- 휴대폰번호
    mobile_num varchar(1000),
    -- 이메일등록구분코드(직접입력, 코드선택)
    email_reg_typ_cd varchar(20),
    -- 이메일id
    email_id varchar(40),
    -- 이메일주소코드
    email_addr_cd varchar(20),
    -- 전체이메일주소
    full_email_addr varchar(200),
    -- 2차인증여부
    fa_auth_yn varchar(2),
    -- 2차인증구분코드
    fa_auth_typ_cd varchar(2),
    -- 마지막로그인일시
    last_login_dttm timestamp,
    -- 마지막비밀번호변경일시
    last_pw_modi_dttm timestamp,
    -- 비밀번호유효일시(3개월)
    pw_expr_dttm timestamp,
    -- 관리자상태코드
    admin_stat_cd varchar(2),
    -- 권한그룹관리고유id
    admin_auth_grp_uuid varchar(40),
    -- 관리자권한고유id
    admin_auth_uuid varchar(40),
    -- 비밀번호 실패 횟수
    password_fail_cnt int default 0,
    -- 삭제여부
    del_yn varchar(2) default 'n',
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (admin_uuid)
) without oids;


create table auth_menu_mpp
(
    -- 관리자권한메뉴매핑고유id
    admin_auth_menu_mpp_uuid varchar(40) not null,
    -- 관리자권한고유id
    admin_auth_uuid varchar(40) not null,
    -- 메뉴고유id
    menu_uuid varchar(40) not null,
    -- 노출여부
    view_yn varchar(2) default 'n',
    -- 조회가능여부
    srch_yn varchar(2) default 'n',
    -- 저장가능여부
    save_yn varchar(2) default 'n',
    -- 요청가능여부
    req_yn varchar(2) default 'n',
    -- 결재가능여부(승인/반려)
    appr_yn varchar(2) default 'n',
    -- 출력가능여부
    print_yn varchar(2) default 'n',
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (admin_auth_menu_mpp_uuid)
) without oids;


create table batch_exect_log
(
    -- 배치실행이력고유id
    batch_exect_log_uuid varchar(40) not null,
    -- 배치마스터고유id
    batch_mst_uuid varchar(40) not null unique,
    -- 배치jobid
    batch_job_id varchar(20) not null,
    -- 배치실행구분코드(자동/수동(재실행/재처리))
    batch_exect_typ_cd varchar(10),
    -- 배치실행요청파라미터
    batch_exec_argmnt varchar(200),
    -- 배치 실행 시작 일시
    batch_stt_dttm varchar(14) not null,
    -- 배치실행종료일시(yyyymmddhh24miss)
    batch_stp_dttm varchar(14),
    -- 배치대상건수
    batch_tgt_cnt decimal default 0,
    batch_s_cnt decimal default 0,
    batch_f_cnt decimal default 0,
    -- 결과코드
    rslt_cd varchar(10),
    -- 결과메시지
    rslt_msg varchar(100),
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (batch_exect_log_uuid)
) without oids;


create table batch_mst
(
    -- 배치마스터고유id
    batch_mst_uuid varchar(40) not null unique,
    -- 배치jobid
    batch_job_id varchar(20) not null,
    -- 배치job명
    batch_job_nm varchar(50) not null,
    -- 배치job설명
    batch_job_desc varchar(200),
    -- 배치주기(d:매일 w:매주 m:매달 h:시간 t:분 s:초)
    batch_cycle varchar(10) not null,
    -- 배치실행일시(yyyymmddhh24miss)
    batch_exect_dttm varchar(14) not null,
    -- 삭제여부
    del_yn varchar(2) default 'n',
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (batch_mst_uuid)
) without oids;


create table board
(
    -- 게시판고유id
    board_uuid varchar(40) not null,
    -- 카테고리코드(00:공지사항)
    board_ctgry_cd varchar(10) not null,
    -- 노출구분코드(00:전체)
    view_typ_cd varchar(10) not null,
    -- 게시물상태분류구분코드(0000:일반 9999:긴급)
    board_status_typ_cd varchar(10),
    -- 적용시작일자
    stt_dt varchar(8),
    -- 적용시작시간
    stt_tm varchar(6) default '000000',
    -- 적용종료일자
    stp_dt varchar(8),
    -- 적용종료시간
    stp_tm varchar(6) default '000000',
    -- title
    title varchar(50),
    -- 내용
    cntnt varchar(4000),
    -- 노출여부
    view_yn varchar(2) default 'y',
    -- 삭제여부
    del_yn varchar(2) default 'y',
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (board_uuid)
) without oids;


create table comm_cd_dtl
(
    -- 공통코드상세고유id
    comm_cd_dtl_uuid varchar(40) not null,
    -- 공통코드그룹고유id
    comm_cd_grp_uuid varchar(40) not null,
    -- 공통코드
    comm_cd varchar(30) not null,
    -- 공통코드명
    comm_cd_nm varchar(100),
    -- 공통코드설명
    comm_cd_desc varchar(200),
    -- 예비코드01
    ref01 varchar(20),
    -- 예비코드02
    ref02 varchar(20),
    -- 예비코드03
    ref03 varchar(20),
    -- 예비코드04
    ref04 varchar(20),
    -- 예비코드05
    ref05 varchar(20),
    -- 예비코드06
    ref06 varchar(20),
    -- 예비코드07
    ref07 varchar(20),
    -- 예비코드08
    ref08 varchar(20),
    -- 예비코드09
    ref09 varchar(20),
    -- 예비코드10
    ref10 varchar(20),
    -- 정렬순서
    sort_seq decimal default 1,
    -- 삭제여부
    del_yn varchar(2) default 'y',
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (comm_cd_dtl_uuid)
) without oids;


create table comm_cd_mst
(
    -- 공통코드그룹고유id
    comm_cd_grp_uuid varchar(40) not null,
    -- 공통코드그룹id
    comm_cd_grp_id varchar(20) not null unique,
    -- 공통코드그룹명
    comm_cd_grp_nm varchar(100),
    -- 공통코드그룹설명
    comm_cd_grp_desc varchar(200),
    -- 예비코드01
    ref01 varchar(20),
    -- 예비코드02
    ref02 varchar(20),
    -- 예비코드03
    ref03 varchar(20),
    -- 예비코드04
    ref04 varchar(20),
    -- 예비코드05
    ref05 varchar(20),
    -- 예비코드06
    ref06 varchar(20),
    -- 예비코드07
    ref07 varchar(20),
    -- 예비코드08
    ref08 varchar(20),
    -- 예비코드09
    ref09 varchar(20),
    -- 예비코드10
    ref10 varchar(20),
    -- 정렬순서
    sort_seq decimal default 1,
    -- 삭제여부
    del_yn varchar(2) default 'y',
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (comm_cd_grp_uuid)
) without oids;


create table file_mst
(
    -- 첨부파일고유id ( file_mst.file_uuid )
    --
    file_uuid varchar(40) not null,
    -- 첨부파일명
    file_nm varchar(50) not null,
    -- 파일경로
    file_path varchar(100),
    -- 파일경로url
    file_path_url varchar(100),
    -- 노출파일명
    view_file_nm varchar(50),
    -- 첨부파일크기
    file_size varchar(20),
    -- 연결고유id
    combine_uuid varchar(40),
    -- 정렬순서
    sort_seq decimal default 1,
    -- 삭제여부
    del_yn varchar(2) default 'y',
    atchmfl_cnnc_uuid varchar(40),
    login_view_yn varchar(2),
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (file_uuid)
) without oids;


create table locale_message_mst
(
    -- 지역메시지마스터고유id
    locale_msg_mst_uuid varchar(40) not null unique,
    -- 메시지코드
    msg_cd varchar(20) not null,
    -- 메시지한국어
    msg_ko varchar(200),
    -- 메시지영어
    msg_en varchar(200),
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (locale_msg_mst_uuid)
) without oids;


create table login_log
(
    -- 로그인이력고유id
    login_log_uuid varchar(40) not null unique,
    -- 관리자로그인id
    admin_login_id varchar(20),
    -- ip주소
    ip_addr varchar(20),
    -- user_agent
    user_agent varchar(2000),
    -- 페이로드
    payload text,
    -- 결과코드
    rslt_cd varchar(10) not null,
    -- 결과메시지
    rslt_msg varchar(100) not null,
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (login_log_uuid)
) without oids;


create table menu_mst
(
    -- 메뉴고유id
    menu_uuid varchar(40) not null unique,
    -- 메뉴코드
    menu_cd varchar(40) not null,
    -- 메뉴명
    menu_nm varchar(50) not null,
    -- 메뉴설명
    menu_desc varchar(1000),
    -- 메뉴아이콘이미지경로
    menu_icon_img_path varchar(50),
    -- 메뉴url
    menu_url varchar(200),
    -- 메뉴깊이
    menu_dept decimal default 1,
    -- 상위메뉴고유id
    upper_menu_uuid varchar(40),
    -- 상위메뉴코드
    upper_menu_cd varchar(20),
    -- 정렬순서
    sort_seq decimal not null,
    -- 노출여부
    view_yn varchar(2),
    -- 삭제여부
    del_yn varchar(2) default 'n',
    -- 생성자고유id
    crtr_uuid varchar(40) not null,
    -- 생성일시
    crtn_dttm timestamp not null,
    -- 변경자고유id
    modr_uuid varchar(40) not null,
    -- 변경일시
    modi_dttm timestamp not null,
    primary key (menu_uuid)
) without oids;



/* create foreign keys */

alter table auth_menu_mpp
    add foreign key (admin_auth_uuid)
        references admin_auth_grp_dtl (admin_auth_uuid)
        on update restrict
        on delete restrict
;


alter table admin_auth_grp_dtl
    add foreign key (admin_auth_grp_uuid)
        references admin_auth_grp_mst (admin_auth_grp_uuid)
        on update restrict
        on delete restrict
;


alter table batch_exect_log
    add foreign key (batch_mst_uuid)
        references batch_mst (batch_mst_uuid)
        on update restrict
        on delete restrict
;


alter table comm_cd_dtl
    add foreign key (comm_cd_grp_uuid)
        references comm_cd_mst (comm_cd_grp_uuid)
        on update restrict
        on delete restrict
;



/* comments */

comment on column access_log.access_log_uuid is '접근이력 고유id';
comment on column access_log.admin_uuid is '관리자고유id';
comment on column access_log.access_typ_cd is '접근 유형 코드(page_access, api_access)';
comment on column access_log.url is 'url';
comment on column access_log.http_method is 'method';
comment on column access_log.params is 'params';
comment on column access_log.payload is '페이로드';
comment on column access_log.ip_addr is 'ip주소';
comment on column access_log.user_agent is 'user_agent';
comment on column access_log.full_url is '전체 url';
comment on column access_log.proc_typ_cd is '처리구분코드( save:저장 search:조회 close:마감 excel_down:엑셀 pay_req : 결제요청 apply : 승인)';
comment on column access_log.menu_cd is '메뉴코드';
comment on column access_log.crtr_uuid is '생성자고유id';
comment on column access_log.crtn_dttm is '생성일시';
comment on column access_log.modr_uuid is '변경자고유id';
comment on column access_log.modi_dttm is '변경일시';
comment on column admin_auth_grp_dtl.admin_auth_uuid is '관리자권한고유id';
comment on column admin_auth_grp_dtl.admin_auth_grp_uuid is '권한그룹관리고유id';
comment on column admin_auth_grp_dtl.admin_auth_desc is '관리자 권한 설명';
comment on column admin_auth_grp_dtl.admin_auth_nm is '관리자 권한 명';
comment on column admin_auth_grp_dtl.del_yn is '삭제여부';
comment on column admin_auth_grp_dtl.crtr_uuid is '생성자고유id';
comment on column admin_auth_grp_dtl.crtn_dttm is '생성일시';
comment on column admin_auth_grp_dtl.modr_uuid is '변경자고유id';
comment on column admin_auth_grp_dtl.modi_dttm is '변경일시';
comment on column admin_auth_grp_mst.admin_auth_grp_uuid is '권한그룹관리고유id';
comment on column admin_auth_grp_mst.admin_auth_grp_nm is '관리자권한그룹명';
comment on column admin_auth_grp_mst.admin_auth_grp_desc is '관리자권한그룹설명';
comment on column admin_auth_grp_mst.del_yn is '삭제여부';
comment on column admin_auth_grp_mst.crtr_uuid is '생성자고유id';
comment on column admin_auth_grp_mst.crtn_dttm is '생성일시';
comment on column admin_auth_grp_mst.modr_uuid is '변경자고유id';
comment on column admin_auth_grp_mst.modi_dttm is '변경일시';
comment on column admin_mst.admin_uuid is '관리자고유id';
comment on column admin_mst.admin_login_id is '관리자로그인id';
comment on column admin_mst.admin_pw is '관리자비밀번호';
comment on column admin_mst.admin_nm is '관리자명';
comment on column admin_mst.mobile_num is '휴대폰번호';
comment on column admin_mst.email_reg_typ_cd is '이메일등록구분코드(직접입력, 코드선택)';
comment on column admin_mst.email_id is '이메일id';
comment on column admin_mst.email_addr_cd is '이메일주소코드';
comment on column admin_mst.full_email_addr is '전체이메일주소';
comment on column admin_mst.fa_auth_yn is '2차인증여부';
comment on column admin_mst.fa_auth_typ_cd is '2차인증구분코드';
comment on column admin_mst.last_login_dttm is '마지막로그인일시';
comment on column admin_mst.last_pw_modi_dttm is '마지막비밀번호변경일시';
comment on column admin_mst.pw_expr_dttm is '비밀번호유효일시(3개월)';
comment on column admin_mst.admin_stat_cd is '관리자상태코드';
comment on column admin_mst.admin_auth_grp_uuid is '권한그룹관리고유id';
comment on column admin_mst.admin_auth_uuid is '관리자권한고유id';
comment on column admin_mst.password_fail_cnt is '비밀번호 실패 횟수';
comment on column admin_mst.del_yn is '삭제여부';
comment on column admin_mst.crtr_uuid is '생성자고유id';
comment on column admin_mst.crtn_dttm is '생성일시';
comment on column admin_mst.modr_uuid is '변경자고유id';
comment on column admin_mst.modi_dttm is '변경일시';
comment on column auth_menu_mpp.admin_auth_menu_mpp_uuid is '관리자권한메뉴매핑고유id';
comment on column auth_menu_mpp.admin_auth_uuid is '관리자권한고유id';
comment on column auth_menu_mpp.menu_uuid is '메뉴고유id';
comment on column auth_menu_mpp.view_yn is '노출여부';
comment on column auth_menu_mpp.srch_yn is '조회가능여부';
comment on column auth_menu_mpp.save_yn is '저장가능여부';
comment on column auth_menu_mpp.req_yn is '요청가능여부';
comment on column auth_menu_mpp.appr_yn is '결재가능여부(승인/반려)';
comment on column auth_menu_mpp.print_yn is '출력가능여부';
comment on column auth_menu_mpp.crtr_uuid is '생성자고유id';
comment on column auth_menu_mpp.crtn_dttm is '생성일시';
comment on column auth_menu_mpp.modr_uuid is '변경자고유id';
comment on column auth_menu_mpp.modi_dttm is '변경일시';
comment on column batch_exect_log.batch_exect_log_uuid is '배치실행이력고유id';
comment on column batch_exect_log.batch_mst_uuid is '배치마스터고유id';
comment on column batch_exect_log.batch_job_id is '배치jobid';
comment on column batch_exect_log.batch_exect_typ_cd is '배치실행구분코드(자동/수동(재실행/재처리))';
comment on column batch_exect_log.batch_exec_argmnt is '배치실행요청파라미터';
comment on column batch_exect_log.batch_stt_dttm is '배치 실행 시작 일시';
comment on column batch_exect_log.batch_stp_dttm is '배치실행종료일시(yyyymmddhh24miss)';
comment on column batch_exect_log.batch_tgt_cnt is '배치대상건수';
comment on column batch_exect_log.rslt_cd is '결과코드';
comment on column batch_exect_log.rslt_msg is '결과메시지';
comment on column batch_exect_log.crtr_uuid is '생성자고유id';
comment on column batch_exect_log.crtn_dttm is '생성일시';
comment on column batch_exect_log.modr_uuid is '변경자고유id';
comment on column batch_exect_log.modi_dttm is '변경일시';
comment on column batch_mst.batch_mst_uuid is '배치마스터고유id';
comment on column batch_mst.batch_job_id is '배치jobid';
comment on column batch_mst.batch_job_nm is '배치job명';
comment on column batch_mst.batch_job_desc is '배치job설명';
comment on column batch_mst.batch_cycle is '배치주기(d:매일 w:매주 m:매달 h:시간 t:분 s:초)';
comment on column batch_mst.batch_exect_dttm is '배치실행일시(yyyymmddhh24miss)';
comment on column batch_mst.del_yn is '삭제여부';
comment on column batch_mst.crtr_uuid is '생성자고유id';
comment on column batch_mst.crtn_dttm is '생성일시';
comment on column batch_mst.modr_uuid is '변경자고유id';
comment on column batch_mst.modi_dttm is '변경일시';
comment on column board.board_uuid is '게시판고유id';
comment on column board.board_ctgry_cd is '카테고리코드(00:공지사항)';
comment on column board.view_typ_cd is '노출구분코드(00:전체)';
comment on column board.board_status_typ_cd is '게시물상태분류구분코드(0000:일반 9999:긴급)';
comment on column board.stt_dt is '적용시작일자';
comment on column board.stt_tm is '적용시작시간';
comment on column board.stp_dt is '적용종료일자';
comment on column board.stp_tm is '적용종료시간';
comment on column board.title is 'title';
comment on column board.cntnt is '내용';
comment on column board.view_yn is '노출여부';
comment on column board.del_yn is '삭제여부';
comment on column board.crtr_uuid is '생성자고유id';
comment on column board.crtn_dttm is '생성일시';
comment on column board.modr_uuid is '변경자고유id';
comment on column board.modi_dttm is '변경일시';
comment on column comm_cd_dtl.comm_cd_dtl_uuid is '공통코드상세고유id';
comment on column comm_cd_dtl.comm_cd_grp_uuid is '공통코드그룹고유id';
comment on column comm_cd_dtl.comm_cd is '공통코드';
comment on column comm_cd_dtl.comm_cd_nm is '공통코드명';
comment on column comm_cd_dtl.comm_cd_desc is '공통코드설명';
comment on column comm_cd_dtl.ref01 is '예비코드01';
comment on column comm_cd_dtl.ref02 is '예비코드02';
comment on column comm_cd_dtl.ref03 is '예비코드03';
comment on column comm_cd_dtl.ref04 is '예비코드04';
comment on column comm_cd_dtl.ref05 is '예비코드05';
comment on column comm_cd_dtl.ref06 is '예비코드06';
comment on column comm_cd_dtl.ref07 is '예비코드07';
comment on column comm_cd_dtl.ref08 is '예비코드08';
comment on column comm_cd_dtl.ref09 is '예비코드09';
comment on column comm_cd_dtl.ref10 is '예비코드10';
comment on column comm_cd_dtl.sort_seq is '정렬순서';
comment on column comm_cd_dtl.del_yn is '삭제여부';
comment on column comm_cd_dtl.crtr_uuid is '생성자고유id';
comment on column comm_cd_dtl.crtn_dttm is '생성일시';
comment on column comm_cd_dtl.modr_uuid is '변경자고유id';
comment on column comm_cd_dtl.modi_dttm is '변경일시';
comment on column comm_cd_mst.comm_cd_grp_uuid is '공통코드그룹고유id';
comment on column comm_cd_mst.comm_cd_grp_id is '공통코드그룹id';
comment on column comm_cd_mst.comm_cd_grp_nm is '공통코드그룹명';
comment on column comm_cd_mst.comm_cd_grp_desc is '공통코드그룹설명';
comment on column comm_cd_mst.ref01 is '예비코드01';
comment on column comm_cd_mst.ref02 is '예비코드02';
comment on column comm_cd_mst.ref03 is '예비코드03';
comment on column comm_cd_mst.ref04 is '예비코드04';
comment on column comm_cd_mst.ref05 is '예비코드05';
comment on column comm_cd_mst.ref06 is '예비코드06';
comment on column comm_cd_mst.ref07 is '예비코드07';
comment on column comm_cd_mst.ref08 is '예비코드08';
comment on column comm_cd_mst.ref09 is '예비코드09';
comment on column comm_cd_mst.ref10 is '예비코드10';
comment on column comm_cd_mst.sort_seq is '정렬순서';
comment on column comm_cd_mst.del_yn is '삭제여부';
comment on column comm_cd_mst.crtr_uuid is '생성자고유id';
comment on column comm_cd_mst.crtn_dttm is '생성일시';
comment on column comm_cd_mst.modr_uuid is '변경자고유id';
comment on column comm_cd_mst.modi_dttm is '변경일시';
comment on column file_mst.file_uuid is '첨부파일고유id ( file_mst.file_uuid )
';
comment on column file_mst.file_nm is '첨부파일명';
comment on column file_mst.file_path is '파일경로';
comment on column file_mst.file_path_url is '파일경로url';
comment on column file_mst.view_file_nm is '노출파일명';
comment on column file_mst.file_size is '첨부파일크기';
comment on column file_mst.combine_uuid is '연결고유id';
comment on column file_mst.sort_seq is '정렬순서';
comment on column file_mst.del_yn is '삭제여부';
comment on column file_mst.crtr_uuid is '생성자고유id';
comment on column file_mst.crtn_dttm is '생성일시';
comment on column file_mst.modr_uuid is '변경자고유id';
comment on column file_mst.modi_dttm is '변경일시';
comment on column locale_message_mst.locale_msg_mst_uuid is '지역메시지마스터고유id';
comment on column locale_message_mst.msg_cd is '메시지코드';
comment on column locale_message_mst.msg_ko is '메시지한국어';
comment on column locale_message_mst.msg_en is '메시지영어';
comment on column locale_message_mst.crtr_uuid is '생성자고유id';
comment on column locale_message_mst.crtn_dttm is '생성일시';
comment on column locale_message_mst.modr_uuid is '변경자고유id';
comment on column locale_message_mst.modi_dttm is '변경일시';
comment on column login_log.login_log_uuid is '로그인이력고유id';
comment on column login_log.admin_login_id is '관리자로그인id';
comment on column login_log.ip_addr is 'ip주소';
comment on column login_log.user_agent is 'user_agent';
comment on column login_log.payload is '페이로드';
comment on column login_log.rslt_cd is '결과코드';
comment on column login_log.rslt_msg is '결과메시지';
comment on column login_log.crtr_uuid is '생성자고유id';
comment on column login_log.crtn_dttm is '생성일시';
comment on column login_log.modr_uuid is '변경자고유id';
comment on column login_log.modi_dttm is '변경일시';
comment on column menu_mst.menu_uuid is '메뉴고유id';
comment on column menu_mst.menu_cd is '메뉴코드';
comment on column menu_mst.menu_nm is '메뉴명';
comment on column menu_mst.menu_desc is '메뉴설명';
comment on column menu_mst.menu_icon_img_path is '메뉴아이콘이미지경로';
comment on column menu_mst.menu_url is '메뉴url';
comment on column menu_mst.menu_dept is '메뉴깊이';
comment on column menu_mst.upper_menu_uuid is '상위메뉴고유id';
comment on column menu_mst.upper_menu_cd is '상위메뉴코드';
comment on column menu_mst.sort_seq is '정렬순서';
comment on column menu_mst.view_yn is '노출여부';
comment on column menu_mst.del_yn is '삭제여부';
comment on column menu_mst.crtr_uuid is '생성자고유id';
comment on column menu_mst.crtn_dttm is '생성일시';
comment on column menu_mst.modr_uuid is '변경자고유id';
comment on column menu_mst.modi_dttm is '변경일시';



