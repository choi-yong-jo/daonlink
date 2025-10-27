--
-- PostgreSQL database dump
--

\restrict 4RUmIfgigYbbo6KVObRHp3IJ51sJUFEHgaWWvANynECpDVlg8eR1tbO62tBqKxW

-- Dumped from database version 18.0 (Debian 18.0-1.pgdg13+3)
-- Dumped by pg_dump version 18.0 (Debian 18.0-1.pgdg13+3)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: fn_get_admin_name(character varying); Type: FUNCTION; Schema: public; Owner: daon
--

CREATE FUNCTION public.fn_get_admin_name(srchadminuuid character varying) RETURNS character varying
    LANGUAGE plpgsql
    AS $$
DECLARE
    v_admin_name VARCHAR;
BEGIN
    SELECT ADMIN_NM
      INTO v_admin_name
      FROM ADMIN_MST
     WHERE ADMIN_UUID = srchAdminUuid;

    RETURN v_admin_name;
END;
$$;


ALTER FUNCTION public.fn_get_admin_name(srchadminuuid character varying) OWNER TO daon;

--
-- Name: fn_get_code_name(character varying, character varying); Type: FUNCTION; Schema: public; Owner: daon
--

CREATE FUNCTION public.fn_get_code_name(srchcommcdgrpid character varying, srchcommcd character varying) RETURNS character varying
    LANGUAGE plpgsql
    AS $$
DECLARE
    v_code_name VARCHAR;
BEGIN
    SELECT cdd.COMM_CD_NM
      INTO v_code_name
      FROM COMM_CD_MST ccm
     LEFT JOIN COMM_CD_DTL cdd
        ON ccm.COMM_CD_GRP_UUID = cdd.COMM_CD_GRP_UUID
     WHERE ccm.COMM_CD_GRP_ID = srchCommCdGrpId
       AND cdd.COMM_CD = srchCommCd;

    RETURN v_code_name;
END;
$$;


ALTER FUNCTION public.fn_get_code_name(srchcommcdgrpid character varying, srchcommcd character varying) OWNER TO daon;

--
-- Name: fn_get_unique_uuid(); Type: FUNCTION; Schema: public; Owner: daon
--

CREATE FUNCTION public.fn_get_unique_uuid() RETURNS uuid
    LANGUAGE plpgsql
    AS $$
BEGIN
    RETURN lower(
        lpad(to_hex(floor(random() * 4294967295)::bigint), 8, '0') || '-' ||
        lpad(to_hex(floor(random() * 65535)::int), 4, '0') || '-' ||
        '4' || lpad(to_hex(floor(random() * 4095)::int), 3, '0') || '-' ||  -- version 4
        lpad(to_hex((floor(random() * 16383)::int) + 32768), 4, '0') || '-' || -- variant
        lpad(to_hex(floor(random() * 65535)::int), 4, '0') ||
        lpad(to_hex(floor(random() * 65535)::int), 4, '0') ||
        lpad(to_hex(floor(random() * 65535)::int), 4, '0')
    );
END;
$$;


ALTER FUNCTION public.fn_get_unique_uuid() OWNER TO daon;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: access_log; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.access_log (
    access_log_uuid character varying(40) NOT NULL,
    admin_uuid character varying(40) NOT NULL,
    access_typ_cd character varying(20) NOT NULL,
    url character varying(100) NOT NULL,
    http_method character varying(10),
    params text,
    payload text,
    ip_addr character varying(20),
    user_agent character varying(2000),
    full_url character varying(2000) NOT NULL,
    proc_typ_cd character varying(20),
    menu_cd character varying(40) NOT NULL,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.access_log OWNER TO daon;

--
-- Name: COLUMN access_log.access_log_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.access_log_uuid IS '접근이력 고유id';


--
-- Name: COLUMN access_log.admin_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.admin_uuid IS '관리자고유id';


--
-- Name: COLUMN access_log.access_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.access_typ_cd IS '접근 유형 코드(page_access, api_access)';


--
-- Name: COLUMN access_log.url; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.url IS 'url';


--
-- Name: COLUMN access_log.http_method; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.http_method IS 'method';


--
-- Name: COLUMN access_log.params; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.params IS 'params';


--
-- Name: COLUMN access_log.payload; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.payload IS '페이로드';


--
-- Name: COLUMN access_log.ip_addr; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.ip_addr IS 'ip주소';


--
-- Name: COLUMN access_log.user_agent; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.user_agent IS 'user_agent';


--
-- Name: COLUMN access_log.full_url; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.full_url IS '전체 url';


--
-- Name: COLUMN access_log.proc_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.proc_typ_cd IS '처리구분코드( save:저장 search:조회 close:마감 excel_down:엑셀 pay_req : 결제요청 apply : 승인)';


--
-- Name: COLUMN access_log.menu_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.menu_cd IS '메뉴코드';


--
-- Name: COLUMN access_log.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN access_log.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.crtn_dttm IS '생성일시';


--
-- Name: COLUMN access_log.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN access_log.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.access_log.modi_dttm IS '변경일시';


--
-- Name: admin_auth_grp_dtl; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.admin_auth_grp_dtl (
    admin_auth_uuid character varying(40) NOT NULL,
    admin_auth_grp_uuid character varying(40) NOT NULL,
    admin_auth_desc character varying(100),
    admin_auth_nm character varying(50),
    del_yn character varying(2) DEFAULT 'N'::character varying NOT NULL,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.admin_auth_grp_dtl OWNER TO daon;

--
-- Name: COLUMN admin_auth_grp_dtl.admin_auth_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.admin_auth_uuid IS '관리자권한고유id';


--
-- Name: COLUMN admin_auth_grp_dtl.admin_auth_grp_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.admin_auth_grp_uuid IS '권한그룹관리고유id';


--
-- Name: COLUMN admin_auth_grp_dtl.admin_auth_desc; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.admin_auth_desc IS '관리자 권한 설명';


--
-- Name: COLUMN admin_auth_grp_dtl.admin_auth_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.admin_auth_nm IS '관리자 권한 명';


--
-- Name: COLUMN admin_auth_grp_dtl.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.del_yn IS '삭제여부';


--
-- Name: COLUMN admin_auth_grp_dtl.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN admin_auth_grp_dtl.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.crtn_dttm IS '생성일시';


--
-- Name: COLUMN admin_auth_grp_dtl.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN admin_auth_grp_dtl.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_dtl.modi_dttm IS '변경일시';


--
-- Name: admin_auth_grp_mst; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.admin_auth_grp_mst (
    admin_auth_grp_uuid character varying(40) NOT NULL,
    admin_auth_grp_nm character varying(50),
    admin_auth_grp_desc character varying(100),
    del_yn character varying(2) DEFAULT 'n'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.admin_auth_grp_mst OWNER TO daon;

--
-- Name: COLUMN admin_auth_grp_mst.admin_auth_grp_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_mst.admin_auth_grp_uuid IS '권한그룹관리고유id';


--
-- Name: COLUMN admin_auth_grp_mst.admin_auth_grp_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_mst.admin_auth_grp_nm IS '관리자권한그룹명';


--
-- Name: COLUMN admin_auth_grp_mst.admin_auth_grp_desc; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_mst.admin_auth_grp_desc IS '관리자권한그룹설명';


--
-- Name: COLUMN admin_auth_grp_mst.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_mst.del_yn IS '삭제여부';


--
-- Name: COLUMN admin_auth_grp_mst.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_mst.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN admin_auth_grp_mst.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_mst.crtn_dttm IS '생성일시';


--
-- Name: COLUMN admin_auth_grp_mst.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_mst.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN admin_auth_grp_mst.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_auth_grp_mst.modi_dttm IS '변경일시';


--
-- Name: admin_mst; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.admin_mst (
    admin_uuid character varying(40) NOT NULL,
    admin_login_id character varying(20),
    admin_pw character varying(100),
    admin_nm character varying(1000),
    mobile_num character varying(1000),
    email_reg_typ_cd character varying(20),
    email_id character varying(40),
    email_addr_cd character varying(20),
    full_email_addr character varying(200),
    fa_auth_yn character varying(2),
    fa_auth_typ_cd character varying(2),
    last_login_dttm timestamp without time zone,
    last_pw_modi_dttm timestamp without time zone,
    pw_expr_dttm timestamp without time zone,
    admin_auth_grp_uuid character varying(40),
    admin_auth_uuid character varying(40),
    password_fail_cnt integer DEFAULT 0,
    del_yn character varying(2) DEFAULT 'n'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.admin_mst OWNER TO daon;

--
-- Name: COLUMN admin_mst.admin_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.admin_uuid IS '관리자고유id';


--
-- Name: COLUMN admin_mst.admin_login_id; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.admin_login_id IS '관리자로그인id';


--
-- Name: COLUMN admin_mst.admin_pw; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.admin_pw IS '관리자비밀번호';


--
-- Name: COLUMN admin_mst.admin_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.admin_nm IS '관리자명';


--
-- Name: COLUMN admin_mst.mobile_num; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.mobile_num IS '휴대폰번호';


--
-- Name: COLUMN admin_mst.email_reg_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.email_reg_typ_cd IS '이메일등록구분코드(직접입력, 코드선택)';


--
-- Name: COLUMN admin_mst.email_id; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.email_id IS '이메일id';


--
-- Name: COLUMN admin_mst.email_addr_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.email_addr_cd IS '이메일주소코드';


--
-- Name: COLUMN admin_mst.full_email_addr; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.full_email_addr IS '전체이메일주소';


--
-- Name: COLUMN admin_mst.fa_auth_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.fa_auth_yn IS '2차인증여부';


--
-- Name: COLUMN admin_mst.fa_auth_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.fa_auth_typ_cd IS '2차인증구분코드';


--
-- Name: COLUMN admin_mst.last_login_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.last_login_dttm IS '마지막로그인일시';


--
-- Name: COLUMN admin_mst.last_pw_modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.last_pw_modi_dttm IS '마지막비밀번호변경일시';


--
-- Name: COLUMN admin_mst.pw_expr_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.pw_expr_dttm IS '비밀번호유효일시(3개월)';


--
-- Name: COLUMN admin_mst.admin_auth_grp_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.admin_auth_grp_uuid IS '권한그룹관리고유id';


--
-- Name: COLUMN admin_mst.admin_auth_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.admin_auth_uuid IS '관리자권한고유id';


--
-- Name: COLUMN admin_mst.password_fail_cnt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.password_fail_cnt IS '비밀번호 실패 횟수';


--
-- Name: COLUMN admin_mst.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.del_yn IS '삭제여부';


--
-- Name: COLUMN admin_mst.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN admin_mst.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.crtn_dttm IS '생성일시';


--
-- Name: COLUMN admin_mst.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN admin_mst.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.admin_mst.modi_dttm IS '변경일시';


--
-- Name: auth_menu_mpp; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.auth_menu_mpp (
    admin_auth_menu_mpp_uuid character varying(40) NOT NULL,
    admin_auth_uuid character varying(40) NOT NULL,
    menu_uuid character varying(40) NOT NULL,
    view_yn character varying(2) DEFAULT 'n'::character varying,
    srch_yn character varying(2) DEFAULT 'n'::character varying,
    save_yn character varying(2) DEFAULT 'n'::character varying,
    req_yn character varying(2) DEFAULT 'n'::character varying,
    appr_yn character varying(2) DEFAULT 'n'::character varying,
    print_yn character varying(2) DEFAULT 'n'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.auth_menu_mpp OWNER TO daon;

--
-- Name: COLUMN auth_menu_mpp.admin_auth_menu_mpp_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.admin_auth_menu_mpp_uuid IS '관리자권한메뉴매핑고유id';


--
-- Name: COLUMN auth_menu_mpp.admin_auth_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.admin_auth_uuid IS '관리자권한고유id';


--
-- Name: COLUMN auth_menu_mpp.menu_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.menu_uuid IS '메뉴고유id';


--
-- Name: COLUMN auth_menu_mpp.view_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.view_yn IS '노출여부';


--
-- Name: COLUMN auth_menu_mpp.srch_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.srch_yn IS '조회가능여부';


--
-- Name: COLUMN auth_menu_mpp.save_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.save_yn IS '저장가능여부';


--
-- Name: COLUMN auth_menu_mpp.req_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.req_yn IS '요청가능여부';


--
-- Name: COLUMN auth_menu_mpp.appr_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.appr_yn IS '결재가능여부(승인/반려)';


--
-- Name: COLUMN auth_menu_mpp.print_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.print_yn IS '출력가능여부';


--
-- Name: COLUMN auth_menu_mpp.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN auth_menu_mpp.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.crtn_dttm IS '생성일시';


--
-- Name: COLUMN auth_menu_mpp.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN auth_menu_mpp.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.auth_menu_mpp.modi_dttm IS '변경일시';


--
-- Name: board; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.board (
    board_uuid character varying(40) NOT NULL,
    board_ctgry_cd character varying(10) NOT NULL,
    board_stat_typ_cd character varying(10),
    view_yn character varying(2) DEFAULT 'Y'::character varying,
    view_stt_dt character varying(8),
    view_stt_tm character varying(6) DEFAULT '000000'::character varying,
    view_stp_dt character varying(8),
    view_stp_tm character varying(6) DEFAULT '000000'::character varying,
    title character varying(50),
    cntnt character varying(4000),
    atchmfl_cnnc_uuid character varying(40),
    del_yn character varying(2) DEFAULT 'N'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone DEFAULT now() NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone DEFAULT now() NOT NULL
);


ALTER TABLE public.board OWNER TO daon;

--
-- Name: COLUMN board.board_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.board_uuid IS '게시판고유ID';


--
-- Name: COLUMN board.board_ctgry_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.board_ctgry_cd IS '게시판카테고리코드(00:공지사항)';


--
-- Name: COLUMN board.board_stat_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.board_stat_typ_cd IS '게시물상태구분코드(0000:일반 9999:긴급)';


--
-- Name: COLUMN board.view_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.view_yn IS '노출여부';


--
-- Name: COLUMN board.view_stt_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.view_stt_dt IS '노출시작일자';


--
-- Name: COLUMN board.view_stt_tm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.view_stt_tm IS '노출시작시간';


--
-- Name: COLUMN board.view_stp_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.view_stp_dt IS '노출종료일자';


--
-- Name: COLUMN board.view_stp_tm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.view_stp_tm IS '노출종료시간';


--
-- Name: COLUMN board.title; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.title IS '제목';


--
-- Name: COLUMN board.cntnt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.cntnt IS '내용';


--
-- Name: COLUMN board.atchmfl_cnnc_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.atchmfl_cnnc_uuid IS '첨부파일연결고유ID';


--
-- Name: COLUMN board.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.del_yn IS '삭제여부';


--
-- Name: COLUMN board.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN board.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.crtn_dttm IS '생성일시';


--
-- Name: COLUMN board.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN board.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.board.modi_dttm IS '변경일시';


--
-- Name: comm_cd_dtl; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.comm_cd_dtl (
    comm_cd_dtl_uuid character varying(40) NOT NULL,
    comm_cd_grp_uuid character varying(40) NOT NULL,
    comm_cd character varying(30) NOT NULL,
    comm_cd_nm character varying(100),
    comm_cd_desc character varying(200),
    ref01 character varying(20),
    ref02 character varying(20),
    ref03 character varying(20),
    ref04 character varying(20),
    ref05 character varying(20),
    ref06 character varying(20),
    ref07 character varying(20),
    ref08 character varying(20),
    ref09 character varying(20),
    ref10 character varying(20),
    sort_seq numeric DEFAULT 1,
    del_yn character varying(2) DEFAULT 'y'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.comm_cd_dtl OWNER TO daon;

--
-- Name: COLUMN comm_cd_dtl.comm_cd_dtl_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.comm_cd_dtl_uuid IS '공통코드상세고유id';


--
-- Name: COLUMN comm_cd_dtl.comm_cd_grp_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.comm_cd_grp_uuid IS '공통코드그룹고유id';


--
-- Name: COLUMN comm_cd_dtl.comm_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.comm_cd IS '공통코드';


--
-- Name: COLUMN comm_cd_dtl.comm_cd_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.comm_cd_nm IS '공통코드명';


--
-- Name: COLUMN comm_cd_dtl.comm_cd_desc; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.comm_cd_desc IS '공통코드설명';


--
-- Name: COLUMN comm_cd_dtl.ref01; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref01 IS '예비코드01';


--
-- Name: COLUMN comm_cd_dtl.ref02; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref02 IS '예비코드02';


--
-- Name: COLUMN comm_cd_dtl.ref03; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref03 IS '예비코드03';


--
-- Name: COLUMN comm_cd_dtl.ref04; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref04 IS '예비코드04';


--
-- Name: COLUMN comm_cd_dtl.ref05; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref05 IS '예비코드05';


--
-- Name: COLUMN comm_cd_dtl.ref06; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref06 IS '예비코드06';


--
-- Name: COLUMN comm_cd_dtl.ref07; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref07 IS '예비코드07';


--
-- Name: COLUMN comm_cd_dtl.ref08; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref08 IS '예비코드08';


--
-- Name: COLUMN comm_cd_dtl.ref09; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref09 IS '예비코드09';


--
-- Name: COLUMN comm_cd_dtl.ref10; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.ref10 IS '예비코드10';


--
-- Name: COLUMN comm_cd_dtl.sort_seq; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.sort_seq IS '정렬순서';


--
-- Name: COLUMN comm_cd_dtl.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.del_yn IS '삭제여부';


--
-- Name: COLUMN comm_cd_dtl.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN comm_cd_dtl.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.crtn_dttm IS '생성일시';


--
-- Name: COLUMN comm_cd_dtl.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN comm_cd_dtl.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_dtl.modi_dttm IS '변경일시';


--
-- Name: comm_cd_mst; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.comm_cd_mst (
    comm_cd_grp_uuid character varying(40) NOT NULL,
    comm_cd_grp_id character varying(20) NOT NULL,
    comm_cd_grp_nm character varying(100),
    comm_cd_grp_desc character varying(200),
    ref01 character varying(20),
    ref02 character varying(20),
    ref03 character varying(20),
    ref04 character varying(20),
    ref05 character varying(20),
    ref06 character varying(20),
    ref07 character varying(20),
    ref08 character varying(20),
    ref09 character varying(20),
    ref10 character varying(20),
    sort_seq numeric DEFAULT 1,
    del_yn character varying(2) DEFAULT 'y'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.comm_cd_mst OWNER TO daon;

--
-- Name: COLUMN comm_cd_mst.comm_cd_grp_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.comm_cd_grp_uuid IS '공통코드그룹고유id';


--
-- Name: COLUMN comm_cd_mst.comm_cd_grp_id; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.comm_cd_grp_id IS '공통코드그룹id';


--
-- Name: COLUMN comm_cd_mst.comm_cd_grp_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.comm_cd_grp_nm IS '공통코드그룹명';


--
-- Name: COLUMN comm_cd_mst.comm_cd_grp_desc; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.comm_cd_grp_desc IS '공통코드그룹설명';


--
-- Name: COLUMN comm_cd_mst.ref01; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref01 IS '예비코드01';


--
-- Name: COLUMN comm_cd_mst.ref02; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref02 IS '예비코드02';


--
-- Name: COLUMN comm_cd_mst.ref03; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref03 IS '예비코드03';


--
-- Name: COLUMN comm_cd_mst.ref04; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref04 IS '예비코드04';


--
-- Name: COLUMN comm_cd_mst.ref05; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref05 IS '예비코드05';


--
-- Name: COLUMN comm_cd_mst.ref06; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref06 IS '예비코드06';


--
-- Name: COLUMN comm_cd_mst.ref07; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref07 IS '예비코드07';


--
-- Name: COLUMN comm_cd_mst.ref08; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref08 IS '예비코드08';


--
-- Name: COLUMN comm_cd_mst.ref09; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref09 IS '예비코드09';


--
-- Name: COLUMN comm_cd_mst.ref10; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.ref10 IS '예비코드10';


--
-- Name: COLUMN comm_cd_mst.sort_seq; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.sort_seq IS '정렬순서';


--
-- Name: COLUMN comm_cd_mst.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.del_yn IS '삭제여부';


--
-- Name: COLUMN comm_cd_mst.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN comm_cd_mst.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.crtn_dttm IS '생성일시';


--
-- Name: COLUMN comm_cd_mst.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN comm_cd_mst.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.comm_cd_mst.modi_dttm IS '변경일시';


--
-- Name: company_his; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.company_his (
    company_his_uuid character varying(40) NOT NULL,
    change_typ_cd character varying(10),
    company_uuid character varying(40),
    company_typ_cd character varying(10),
    company_cd character varying(10),
    company_nm character varying(200),
    biz_num character varying(50),
    corp_num character varying(50),
    industry_cd character varying(10),
    biz_typ_cd character varying(10),
    president_nm character varying(100),
    main_call_num character varying(20),
    company_zip_cd character varying(200),
    company_addr character varying(200),
    company_dtl_addr character varying(200),
    contract_stt_dt character varying(8),
    contract_stp_dt character varying(8),
    del_yn character varying(2),
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.company_his OWNER TO daon;

--
-- Name: COLUMN company_his.company_his_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.company_his_uuid IS '업체변경이력고유id';


--
-- Name: COLUMN company_his.change_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.change_typ_cd IS '변경구분';


--
-- Name: COLUMN company_his.company_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.company_uuid IS '업체고유id';


--
-- Name: COLUMN company_his.company_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.company_typ_cd IS '업체구분코드';


--
-- Name: COLUMN company_his.company_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.company_cd IS '업체코드';


--
-- Name: COLUMN company_his.company_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.company_nm IS '업체명';


--
-- Name: COLUMN company_his.biz_num; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.biz_num IS '사업자번호';


--
-- Name: COLUMN company_his.corp_num; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.corp_num IS '법인번호';


--
-- Name: COLUMN company_his.industry_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.industry_cd IS '업종코드';


--
-- Name: COLUMN company_his.biz_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.biz_typ_cd IS '업태코드';


--
-- Name: COLUMN company_his.president_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.president_nm IS '대표자명';


--
-- Name: COLUMN company_his.main_call_num; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.main_call_num IS '대표전화번호';


--
-- Name: COLUMN company_his.company_zip_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.company_zip_cd IS '우편번호';


--
-- Name: COLUMN company_his.company_addr; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.company_addr IS '업체주소';


--
-- Name: COLUMN company_his.company_dtl_addr; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.company_dtl_addr IS '업체상세주소';


--
-- Name: COLUMN company_his.contract_stt_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.contract_stt_dt IS '계약시작일자';


--
-- Name: COLUMN company_his.contract_stp_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.contract_stp_dt IS '계약종료일자';


--
-- Name: COLUMN company_his.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.del_yn IS '삭제여부';


--
-- Name: COLUMN company_his.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN company_his.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.crtn_dttm IS '생성일시';


--
-- Name: COLUMN company_his.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN company_his.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_his.modi_dttm IS '변경일시';


--
-- Name: company_mst; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.company_mst (
    company_uuid character varying(40) NOT NULL,
    company_typ_cd character varying(10),
    company_cd character varying(10),
    company_nm character varying(200),
    biz_num character varying(50),
    corp_num character varying(50),
    industry_cd character varying(10),
    biz_typ_cd character varying,
    president_nm character varying(100),
    main_call_num character varying(20),
    company_zip_cd character varying(200),
    company_addr character varying(200),
    company_dtl_addr character varying(200),
    contract_stt_dt character varying(8),
    contract_stp_dt character varying(8),
    del_yn character varying(2) DEFAULT 'N'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone DEFAULT now() NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone DEFAULT now() NOT NULL
);


ALTER TABLE public.company_mst OWNER TO daon;

--
-- Name: TABLE company_mst; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON TABLE public.company_mst IS '업체관리마스터';


--
-- Name: COLUMN company_mst.company_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.company_uuid IS '업체고유id';


--
-- Name: COLUMN company_mst.company_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.company_typ_cd IS '업체구분코드';


--
-- Name: COLUMN company_mst.company_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.company_cd IS '업체코드';


--
-- Name: COLUMN company_mst.company_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.company_nm IS '업체명';


--
-- Name: COLUMN company_mst.biz_num; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.biz_num IS '사업자번호';


--
-- Name: COLUMN company_mst.corp_num; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.corp_num IS '법인번호';


--
-- Name: COLUMN company_mst.industry_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.industry_cd IS '업종코드';


--
-- Name: COLUMN company_mst.biz_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.biz_typ_cd IS '업태코드';


--
-- Name: COLUMN company_mst.president_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.president_nm IS '대표자명';


--
-- Name: COLUMN company_mst.main_call_num; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.main_call_num IS '대표전화번호';


--
-- Name: COLUMN company_mst.company_zip_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.company_zip_cd IS '우편번호';


--
-- Name: COLUMN company_mst.company_addr; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.company_addr IS '업체주소';


--
-- Name: COLUMN company_mst.company_dtl_addr; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.company_dtl_addr IS '업체상세주소';


--
-- Name: COLUMN company_mst.contract_stt_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.contract_stt_dt IS '계약시작일자';


--
-- Name: COLUMN company_mst.contract_stp_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.contract_stp_dt IS '계약종료일자';


--
-- Name: COLUMN company_mst.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.del_yn IS '삭제여부';


--
-- Name: COLUMN company_mst.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN company_mst.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.crtn_dttm IS '생성일시';


--
-- Name: COLUMN company_mst.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN company_mst.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.company_mst.modi_dttm IS '변경일시';


--
-- Name: faq; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.faq (
    faq_uuid character varying(40) NOT NULL,
    faq_ctgry_cd character varying(10) NOT NULL,
    view_yn character varying(2) DEFAULT 'Y'::character varying,
    question character varying(50),
    answer character varying(4000),
    del_yn character varying(2) DEFAULT 'N'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone DEFAULT now() NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone DEFAULT now() NOT NULL
);


ALTER TABLE public.faq OWNER TO daon;

--
-- Name: COLUMN faq.faq_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.faq_uuid IS 'FAQ고유ID';


--
-- Name: COLUMN faq.faq_ctgry_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.faq_ctgry_cd IS 'FAQ카테고리코드';


--
-- Name: COLUMN faq.view_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.view_yn IS '노출여부';


--
-- Name: COLUMN faq.question; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.question IS '질문';


--
-- Name: COLUMN faq.answer; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.answer IS '답변';


--
-- Name: COLUMN faq.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.del_yn IS '삭제여부';


--
-- Name: COLUMN faq.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN faq.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.crtn_dttm IS '생성일시';


--
-- Name: COLUMN faq.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN faq.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.faq.modi_dttm IS '변경일시';


--
-- Name: fee_his; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.fee_his (
    fee_his_uuid character varying NOT NULL,
    change_typ_cd character varying(10),
    fee_uuid character varying(40),
    company_uuid character varying(40),
    fee_seq numeric,
    fee_grp_cd character varying(30),
    fee_typ_cd character varying(30),
    pay_method_typ_cd character varying(30),
    pay_method_cd character varying(30),
    fee_amt_typ_cd character varying(30),
    fee_min_amt numeric(18,0),
    fee_val numeric(18,6),
    fee_stt_dt character varying(8),
    fee_stp_dt character varying(8),
    appr_stat_cd character varying(40),
    del_yn character varying(2),
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.fee_his OWNER TO daon;

--
-- Name: COLUMN fee_his.fee_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_uuid IS '수수료고유id';


--
-- Name: COLUMN fee_his.company_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.company_uuid IS '업체고유id';


--
-- Name: COLUMN fee_his.fee_seq; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_seq IS '수수료순번';


--
-- Name: COLUMN fee_his.fee_grp_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_grp_cd IS '수수료그룹코드';


--
-- Name: COLUMN fee_his.fee_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_typ_cd IS '수수료구분코드';


--
-- Name: COLUMN fee_his.pay_method_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.pay_method_typ_cd IS '결제수단구분코드';


--
-- Name: COLUMN fee_his.pay_method_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.pay_method_cd IS '결제수단코드';


--
-- Name: COLUMN fee_his.fee_amt_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_amt_typ_cd IS '수수료금액구분코드';


--
-- Name: COLUMN fee_his.fee_min_amt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_min_amt IS '최저수수료금액';


--
-- Name: COLUMN fee_his.fee_val; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_val IS '수수료값(율/금액)';


--
-- Name: COLUMN fee_his.fee_stt_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_stt_dt IS '수수료시작일자';


--
-- Name: COLUMN fee_his.fee_stp_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.fee_stp_dt IS '수수료종료일자';


--
-- Name: COLUMN fee_his.appr_stat_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.appr_stat_cd IS '결재상태코드';


--
-- Name: COLUMN fee_his.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.del_yn IS '삭제여부';


--
-- Name: COLUMN fee_his.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN fee_his.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.crtn_dttm IS '생성일시';


--
-- Name: COLUMN fee_his.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN fee_his.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_his.modi_dttm IS '변경일시';


--
-- Name: fee_mst; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.fee_mst (
    fee_uuid character varying(40) NOT NULL,
    company_uuid character varying(40),
    fee_seq numeric,
    fee_grp_cd character varying(30),
    fee_typ_cd character varying(30),
    pay_method_typ_cd character varying(30),
    pay_method_cd character varying(30),
    fee_amt_typ_cd character varying(30),
    fee_min_amt numeric(18,0),
    fee_val numeric(18,6),
    fee_stt_dt character varying(8),
    fee_stp_dt character varying(8),
    appr_stat_cd character varying(40),
    del_yn character varying(2) DEFAULT 'N'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone DEFAULT now() NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone DEFAULT now() NOT NULL
);


ALTER TABLE public.fee_mst OWNER TO daon;

--
-- Name: COLUMN fee_mst.fee_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_uuid IS '수수료고유id';


--
-- Name: COLUMN fee_mst.company_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.company_uuid IS '업체고유id';


--
-- Name: COLUMN fee_mst.fee_seq; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_seq IS '수수료순번';


--
-- Name: COLUMN fee_mst.fee_grp_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_grp_cd IS '수수료그룹코드';


--
-- Name: COLUMN fee_mst.fee_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_typ_cd IS '수수료구분코드';


--
-- Name: COLUMN fee_mst.pay_method_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.pay_method_typ_cd IS '결제수단구분코드';


--
-- Name: COLUMN fee_mst.pay_method_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.pay_method_cd IS '결제수단코드';


--
-- Name: COLUMN fee_mst.fee_amt_typ_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_amt_typ_cd IS '수수료금액구분코드';


--
-- Name: COLUMN fee_mst.fee_min_amt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_min_amt IS '최저수수료금액';


--
-- Name: COLUMN fee_mst.fee_val; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_val IS '수수료값(율/금액)';


--
-- Name: COLUMN fee_mst.fee_stt_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_stt_dt IS '수수료시작일자';


--
-- Name: COLUMN fee_mst.fee_stp_dt; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.fee_stp_dt IS '수수료종료일자';


--
-- Name: COLUMN fee_mst.appr_stat_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.appr_stat_cd IS '결재상태코드';


--
-- Name: COLUMN fee_mst.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.del_yn IS '삭제여부';


--
-- Name: COLUMN fee_mst.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN fee_mst.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.crtn_dttm IS '생성일시';


--
-- Name: COLUMN fee_mst.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN fee_mst.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.fee_mst.modi_dttm IS '변경일시';


--
-- Name: file_mst; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.file_mst (
    file_uuid character varying(40) NOT NULL,
    file_nm character varying(50) NOT NULL,
    file_path character varying(100),
    file_path_url character varying(100),
    view_file_nm character varying(50),
    file_size character varying(20),
    sort_seq numeric DEFAULT 1,
    del_yn character varying(2) DEFAULT 'y'::character varying,
    atchmfl_cnnc_uuid character varying(40),
    login_view_yn character varying(2),
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.file_mst OWNER TO daon;

--
-- Name: COLUMN file_mst.file_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.file_uuid IS '첨부파일고유id ( file_mst.file_uuid )
';


--
-- Name: COLUMN file_mst.file_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.file_nm IS '첨부파일명';


--
-- Name: COLUMN file_mst.file_path; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.file_path IS '파일경로';


--
-- Name: COLUMN file_mst.file_path_url; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.file_path_url IS '파일경로url';


--
-- Name: COLUMN file_mst.view_file_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.view_file_nm IS '노출파일명';


--
-- Name: COLUMN file_mst.file_size; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.file_size IS '첨부파일크기';


--
-- Name: COLUMN file_mst.sort_seq; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.sort_seq IS '정렬순서';


--
-- Name: COLUMN file_mst.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.del_yn IS '삭제여부';


--
-- Name: COLUMN file_mst.atchmfl_cnnc_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.atchmfl_cnnc_uuid IS '첨부파일연결고유ID';


--
-- Name: COLUMN file_mst.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN file_mst.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.crtn_dttm IS '생성일시';


--
-- Name: COLUMN file_mst.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN file_mst.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.file_mst.modi_dttm IS '변경일시';


--
-- Name: locale_message_mst; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.locale_message_mst (
    locale_msg_mst_uuid character varying(40) NOT NULL,
    msg_cd character varying(20) NOT NULL,
    msg_ko character varying(200),
    msg_en character varying(200),
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.locale_message_mst OWNER TO daon;

--
-- Name: COLUMN locale_message_mst.locale_msg_mst_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.locale_message_mst.locale_msg_mst_uuid IS '지역메시지마스터고유ID';


--
-- Name: COLUMN locale_message_mst.msg_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.locale_message_mst.msg_cd IS '메시지코드';


--
-- Name: COLUMN locale_message_mst.msg_ko; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.locale_message_mst.msg_ko IS '메시지한국어';


--
-- Name: COLUMN locale_message_mst.msg_en; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.locale_message_mst.msg_en IS '메시지영어';


--
-- Name: COLUMN locale_message_mst.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.locale_message_mst.crtr_uuid IS '생성자고유ID';


--
-- Name: COLUMN locale_message_mst.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.locale_message_mst.crtn_dttm IS '생성일시';


--
-- Name: COLUMN locale_message_mst.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.locale_message_mst.modr_uuid IS '변경자고유ID';


--
-- Name: COLUMN locale_message_mst.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.locale_message_mst.modi_dttm IS '변경일시';


--
-- Name: login_log; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.login_log (
    login_log_uuid character varying(40) NOT NULL,
    admin_login_id character varying(20),
    client_ip character varying(20),
    user_agent character varying(2000),
    rslt_cd character varying(10) NOT NULL,
    rslt_msg character varying(100) NOT NULL,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.login_log OWNER TO daon;

--
-- Name: COLUMN login_log.login_log_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.login_log_uuid IS '로그인이력고유id';


--
-- Name: COLUMN login_log.admin_login_id; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.admin_login_id IS '관리자로그인id';


--
-- Name: COLUMN login_log.client_ip; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.client_ip IS 'client ip주소';


--
-- Name: COLUMN login_log.user_agent; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.user_agent IS 'user_agent';


--
-- Name: COLUMN login_log.rslt_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.rslt_cd IS '결과코드';


--
-- Name: COLUMN login_log.rslt_msg; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.rslt_msg IS '결과메시지';


--
-- Name: COLUMN login_log.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN login_log.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.crtn_dttm IS '생성일시';


--
-- Name: COLUMN login_log.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN login_log.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.login_log.modi_dttm IS '변경일시';


--
-- Name: menu_mst; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.menu_mst (
    menu_uuid character varying(40) NOT NULL,
    menu_nm character varying(50) NOT NULL,
    menu_desc character varying(1000),
    menu_icon_img_path character varying(50),
    menu_url character varying(200),
    menu_dept numeric DEFAULT 1,
    upper_menu_uuid character varying(40),
    sort_seq numeric NOT NULL,
    view_yn character varying(2),
    del_yn character varying(2) DEFAULT 'n'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone NOT NULL
);


ALTER TABLE public.menu_mst OWNER TO daon;

--
-- Name: COLUMN menu_mst.menu_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.menu_uuid IS '메뉴고유id';


--
-- Name: COLUMN menu_mst.menu_nm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.menu_nm IS '메뉴명';


--
-- Name: COLUMN menu_mst.menu_desc; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.menu_desc IS '메뉴설명';


--
-- Name: COLUMN menu_mst.menu_icon_img_path; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.menu_icon_img_path IS '메뉴아이콘이미지경로';


--
-- Name: COLUMN menu_mst.menu_url; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.menu_url IS '메뉴url';


--
-- Name: COLUMN menu_mst.menu_dept; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.menu_dept IS '메뉴깊이';


--
-- Name: COLUMN menu_mst.upper_menu_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.upper_menu_uuid IS '상위메뉴고유id';


--
-- Name: COLUMN menu_mst.sort_seq; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.sort_seq IS '정렬순서';


--
-- Name: COLUMN menu_mst.view_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.view_yn IS '노출여부';


--
-- Name: COLUMN menu_mst.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.del_yn IS '삭제여부';


--
-- Name: COLUMN menu_mst.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN menu_mst.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.crtn_dttm IS '생성일시';


--
-- Name: COLUMN menu_mst.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN menu_mst.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.menu_mst.modi_dttm IS '변경일시';


--
-- Name: qna; Type: TABLE; Schema: public; Owner: daon
--

CREATE TABLE public.qna (
    qna_uuid character varying(40) NOT NULL,
    qna_ctgry_cd character varying(10),
    view_yn character varying(2) DEFAULT 'Y'::character varying,
    title character varying(4000) NOT NULL,
    question character varying(4000),
    question_crtr_uuid character varying(40),
    question_crtn_dttm timestamp without time zone DEFAULT now() NOT NULL,
    answer character varying(4000),
    answer_crtr_uuid character varying(40),
    answer_crtn_dttm timestamp without time zone,
    del_yn character varying(2) DEFAULT 'N'::character varying,
    crtr_uuid character varying(40) NOT NULL,
    crtn_dttm timestamp without time zone DEFAULT now() NOT NULL,
    modr_uuid character varying(40) NOT NULL,
    modi_dttm timestamp without time zone DEFAULT now() NOT NULL
);


ALTER TABLE public.qna OWNER TO daon;

--
-- Name: COLUMN qna.qna_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.qna_uuid IS 'QNA고유ID';


--
-- Name: COLUMN qna.qna_ctgry_cd; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.qna_ctgry_cd IS 'QNA카테고리코드';


--
-- Name: COLUMN qna.view_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.view_yn IS '노출여부';


--
-- Name: COLUMN qna.title; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.title IS '제목';


--
-- Name: COLUMN qna.question; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.question IS '질문';


--
-- Name: COLUMN qna.question_crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.question_crtr_uuid IS '질문작성자고유ID';


--
-- Name: COLUMN qna.question_crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.question_crtn_dttm IS '질문작성일시';


--
-- Name: COLUMN qna.answer; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.answer IS '답변';


--
-- Name: COLUMN qna.answer_crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.answer_crtr_uuid IS '답변작성자고유ID';


--
-- Name: COLUMN qna.answer_crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.answer_crtn_dttm IS '답변작성일시';


--
-- Name: COLUMN qna.del_yn; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.del_yn IS '삭제여부';


--
-- Name: COLUMN qna.crtr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.crtr_uuid IS '생성자고유id';


--
-- Name: COLUMN qna.crtn_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.crtn_dttm IS '생성일시';


--
-- Name: COLUMN qna.modr_uuid; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.modr_uuid IS '변경자고유id';


--
-- Name: COLUMN qna.modi_dttm; Type: COMMENT; Schema: public; Owner: daon
--

COMMENT ON COLUMN public.qna.modi_dttm IS '변경일시';


--
-- Data for Name: access_log; Type: TABLE DATA; Schema: public; Owner: daon
--



--
-- Data for Name: admin_auth_grp_dtl; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.admin_auth_grp_dtl VALUES ('756d52ce-84d3-473f-a7c0-4491e3b3e736', '7c7423e8-6270-456e-a7de-5436957af6c5', NULL, '슈퍼관리자', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-14 15:50:04.739505', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-14 15:50:04.739505');
INSERT INTO public.admin_auth_grp_dtl VALUES ('fafb6f6e-c832-4f9f-bdce-2ffa98d83ebc', '', '테스트용도의 권한입니다.', '테스트 권한 1', 'N', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 11:07:24.190685', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 11:07:24.190685');
INSERT INTO public.admin_auth_grp_dtl VALUES ('f3562504-caf2-4b36-9187-ffe5c5a8380a', '', '111', '테스트 권한 1', 'N', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 11:08:02.662119', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 11:08:02.662119');
INSERT INTO public.admin_auth_grp_dtl VALUES ('aceaf31e-0e4f-4b6a-afe6-8fe75947ceb7', '', '678', '678', 'N', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 11:08:43.390152', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 11:08:43.390152');
INSERT INTO public.admin_auth_grp_dtl VALUES ('83cab6a2-d1b1-45e7-98ad-a71e0108ee44', '', '124', '124', 'N', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 11:09:42.947226', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 11:09:42.947226');
INSERT INTO public.admin_auth_grp_dtl VALUES ('5540f1ac-68c4-48b8-9b7e-ef00e659b705', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '89', '89', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:30:34.701759', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:30:34.701759');
INSERT INTO public.admin_auth_grp_dtl VALUES ('49d37319-73e9-4eef-8e95-031abc70d60b', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '테스트 세부 권한입니다.', '테스트권한', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 16:44:50.814747', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:46:40.795759');
INSERT INTO public.admin_auth_grp_dtl VALUES ('700d5247-f06f-472b-ab5d-568c3f4038d2', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '4', '4', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:43:17.164701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:43:17.164701');
INSERT INTO public.admin_auth_grp_dtl VALUES ('c327e001-ac64-48c0-ba6d-0f67b0fbcd56', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '5', '5', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:43:20.625216', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:43:20.625216');
INSERT INTO public.admin_auth_grp_dtl VALUES ('27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '7c7423e8-6270-456e-a7de-5436957af6c5', '2', '1', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:43:35.564127', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:43:35.564127');
INSERT INTO public.admin_auth_grp_dtl VALUES ('730e3be3-9bc1-4a68-a17a-cb06f4fdd188', '30fbf284-0e6a-4c66-9e1a-5b6be0f865ac', '2222', '1111', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 14:04:27.127575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 14:04:27.127575');


--
-- Data for Name: admin_auth_grp_mst; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.admin_auth_grp_mst VALUES ('7c7423e8-6270-456e-a7de-5436957af6c5', '슈퍼관리자 그룹', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-14 15:48:09.117151', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:12:14.532661');
INSERT INTO public.admin_auth_grp_mst VALUES ('30fbf284-0e6a-4c66-9e1a-5b6be0f865ac', '테스트권한 그룹 2', '테스트권한 그룹 2입니다.', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 08:43:39.206563', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 08:43:39.206563');
INSERT INTO public.admin_auth_grp_mst VALUES ('e92345e3-9380-4670-b1d0-cabcea7b85e8', '테스트권한 그룹 1', '테스트 용도의 권한 그룹 1입니다.', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 16:41:45.979952', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 08:43:54.174658');
INSERT INTO public.admin_auth_grp_mst VALUES ('d0efcc49-6617-43c6-8290-7d7cc4dba096', '124', '124', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 10:12:04.519793', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 10:12:04.519793');


--
-- Data for Name: admin_mst; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.admin_mst VALUES ('0702328e-ce79-4dad-85f1-504f89b26247', 'admin9', '{bcrypt}$2a$10$SFpSOH3F2MStvG82t8vUbum6kCPpE93/ashTvk1ob.DR1bUIhOk66', '테스트', '010-1234-5678', 'NAVER', 'admin9', 'naver.com', 'admin9@naver.com', 'N', 'N', NULL, '2025-10-22 10:49:35.178831', '2026-01-22 10:49:35.178831', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:49:35.178831', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:49:35.178831');
INSERT INTO public.admin_mst VALUES ('ee481313-98ad-408b-bc86-d8de0b72f840', 'daontest', '{bcrypt}$2a$10$eZnWmxVBq/9hjKrkpMol6e7UNSYK5YbTexNsNUxRKfZLcyoe8j9Ny', 'daon', '010-1234-5678', 'NAVER', 'admin4', 'naver.com', 'admin4@naver.com', 'N', 'N', NULL, '2025-10-22 16:58:42.00033', '2026-01-22 16:58:42.00033', 'dc6e4603-7480-47d0-a474-2c52d432d52d', '00313808-eb0c-4f79-9417-4298e2359f49', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 16:58:42.00033', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 16:58:42.00033');
INSERT INTO public.admin_mst VALUES ('c25747f3-5e92-4871-a8d3-d012bb1524ee', 'admin1', '{bcrypt}$2a$10$SanRc3jwYmzx8zj6OHYtv.aEuH97CnoqRDavpb5JSbLajLlw3ZAmC', '테스트', '010-1234-5678', 'NAVER', 'admin1', 'naver.com', 'admin1@naver.com', 'N', 'N', NULL, '2025-10-22 13:54:52.412866', '2026-01-22 13:54:52.412866', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 13:54:52.412866', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 13:54:52.412866');
INSERT INTO public.admin_mst VALUES ('13d70361-2fbf-40cb-9121-50e1d21d81e7', 'admin', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '관리자', '010-1234-5678', 'DAUM', 'admin', 'daum.net', 'admin@daum.net', 'N', 'N', NULL, '2025-10-21 16:56:02.045858', '2026-01-21 16:56:02.045858', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', 'SYSTEM', '2025-10-14 15:07:05.760797', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 14:17:40.751309');
INSERT INTO public.admin_mst VALUES ('1', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('9951e534-3a8a-48ed-89f4-76f7faec1f0a', 'admin61', '{bcrypt}$2a$10$/sQb7uXgRatlw74q458xMe1AVoDPGycKxXOTDj6wypksarl9EO7BO', '테스트', '010-1234-5678', 'NAVER', 'admin61', 'naver.com', 'admin61@naver.com', 'N', 'N', NULL, '2025-10-22 14:04:48.218507', '2026-01-22 14:04:48.218507', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 14:04:48.218507', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 14:04:48.218507');
INSERT INTO public.admin_mst VALUES ('9f7547db-31a3-4846-9059-534612f8a733', 'admin2', '{bcrypt}$2a$10$MKu2Zakn6XCuBIBJ9w8FsOSIk8a3t7wFNz3d6uWnfd2fDaVVqUFEu', '테스트1', '010-2222-2222', 'DAUM', 'admin2', 'daum.net', 'admin2@daum.net', 'N', 'N', NULL, '2025-10-22 13:55:26.313163', '2026-01-22 13:55:26.313163', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 13:55:26.313163', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:14:13.957792');
INSERT INTO public.admin_mst VALUES ('e54a40a0-29e9-405d-85c3-1933ad7732e1', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('d045e1bc-b9b4-46b1-8ee6-2dd403c8b120', 'admin7', '{bcrypt}$2a$10$KvrLCYkAPMjrMqigd6vRs.zOu4cFxIuw6Gqbl9.2NyOJMdch6OuB2', '테스트', '010-1234-5678', 'DAUM', 'admin7', 'daum.net', 'admin7@daum.net', 'N', 'N', NULL, '2025-10-22 10:47:12.628943', '2026-01-22 10:47:12.628943', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:47:12.628943', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:47:12.628943');
INSERT INTO public.admin_mst VALUES ('e54a40a0-29e9-405d-85c3-1933ad7732e3', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('b43f7c4b-4337-49df-b53f-a6b23a41a2f8', 'admin3', '{bcrypt}$2a$10$7ylUozRBqhZXumSyvw.fruc/kspOsYgk9Mx0deF7jteikqlhK5lea', '테스트', '010-1234-5678', 'NAVER', 'admin3', 'naver.com', 'admin3@naver.com', 'Y', 'Y', NULL, '2025-10-22 10:43:56.441122', '2026-01-22 10:43:56.441122', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:43:56.441122', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:11:05.247028');
INSERT INTO public.admin_mst VALUES ('e54a40a0-29e9-405d-85c3-1933ad7732e2', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('fe130fcb-9608-4d3b-9bd3-6e13fb430208', 'admin92', '{bcrypt}$2a$10$lvjvxhPotSteTexnbTfTdumroItxqkkrW3w0R6WbJ8qkluj89s4dW', '테스트', '010-1234-5678', 'DAUM', 'admin3', 'daum.net', 'admin3@daum.net', 'Y', 'Y', NULL, '2025-10-22 13:55:56.932156', '2026-01-22 13:55:56.932156', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 13:55:56.932156', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:02:39.86871');
INSERT INTO public.admin_mst VALUES ('e54a40a0-29e9-405d-85c3-1933ad7732e4', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('e54a40a0-29e9-405d-85c3-1933ad7732e5', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('e54a40a0-29e9-405d-85c3-1933ad7732e6', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('e54a40a0-29e9-405d-85c3-1933ad7732e7', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('e54a40a0-29e9-405d-85c3-1933ad7732e8', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('2', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('3', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('4', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('5', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('6', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('7', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('8', 'hong', '{bcrypt}$2a$10$H6OZpRcWFkkAiJc0iAsLteozLuibrvXHcI5fbkyuhv7ysT18ydfjG', '홍길동123', '010-1111-1112', 'NAVER', 'gdhong1', 'naver.com', 'gdhong1@naver.com', 'N', 'N', NULL, '2025-10-22 09:39:05.531283', '2026-01-22 09:39:05.531283', 'e92345e3-9380-4670-b1d0-cabcea7b85e8', '49d37319-73e9-4eef-8e95-031abc70d60b', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:32:46.708189', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:47:16.24733');
INSERT INTO public.admin_mst VALUES ('70e8a9ad-1af9-4fc0-b08e-cf1c67ebc1f8', 'admin8', '{bcrypt}$2a$10$V9ALpl.sYv0.9fOvOwWUqueccW2.HrIGUSV0WpeFvXvwQmOD8Td4W', '테스트1', '010-1234-5688', 'NAVER', 'admin8', 'naver.com', 'admin8@naver.com', 'Y', 'Y', NULL, '2025-10-22 10:47:44.71347', '2026-01-22 10:47:44.71347', '7c7423e8-6270-456e-a7de-5436957af6c5', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:47:44.71347', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:54:39.191568');
INSERT INTO public.admin_mst VALUES ('a06a7a55-4763-4859-9161-002c23678b51', 'admin999', '{bcrypt}$2a$10$Lk02Gl/cvZhuk1sf31fvh.0PW3FBXHhQ4QRLiN5D0.BZviedP/NJa', '테스트dd', '010-1234-5678', 'NAVER', 'TEST', 'naver.com', 'TEST@naver.com', NULL, NULL, NULL, '2025-10-24 09:59:08.700976', '2026-01-24 09:59:08.700976', '30fbf284-0e6a-4c66-9e1a-5b6be0f865ac', '1f1994dc-d761-40e7-9d09-2dca3447c2f1', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:59:08.700976', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:59:27.812495');


--
-- Data for Name: auth_menu_mpp; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.auth_menu_mpp VALUES ('a5137905-dc16-4390-a8f9-3dec1dc47ff3', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 'a8900056-e949-4900-a07b-4bbe44f4309c', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 16:36:34.846876', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:13:07.313667');
INSERT INTO public.auth_menu_mpp VALUES ('3bf4c506-9487-4d95-8e6b-5e8575d4cb9c', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '64abce69-9870-4960-b721-2142c113ec5a', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:13:05.651591', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:13:05.651591');
INSERT INTO public.auth_menu_mpp VALUES ('d0ccc211-4120-4242-bd26-ff1aaec4b5be', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 'bcdb914c-9579-4d97-846f-d4f0c074cfbd', 'Y', 'N', 'Y', 'N', 'N', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:04:04.934103', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:20:19.992782');
INSERT INTO public.auth_menu_mpp VALUES ('9f88de80-3e44-4670-9f49-92eb58516191', '49d37319-73e9-4eef-8e95-031abc70d60b', 'a97b1f1b-1d4b-4d03-aced-3a6e3c0e0816', 'N', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:36.035741', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:46:53.605717');
INSERT INTO public.auth_menu_mpp VALUES ('00fa8f96-ec87-47c3-a1ee-5b3fad9449c2', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', 'bcdb914c-9579-4d97-846f-d4f0c074cfbd', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.544792', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.544792');
INSERT INTO public.auth_menu_mpp VALUES ('4d411eb2-46a2-4389-ae1a-c6ab58fa5431', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', '37471E71-647B-F9C1-E063-8B11FD0A10DA', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.57935', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.57935');
INSERT INTO public.auth_menu_mpp VALUES ('1ede34c1-81a7-41cd-9e70-bd28652da72d', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', '37471E71-647C-F9C1-E063-8B11FD0A10DA', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.590517', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.590517');
INSERT INTO public.auth_menu_mpp VALUES ('0f6ed4da-68ad-47a0-8f02-f0d0cfb26527', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', '37471E71-647D-F9C1-E063-8B11FD0A10DA', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.607378', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.607378');
INSERT INTO public.auth_menu_mpp VALUES ('1a1e0c15-975f-49b9-a904-265b14732dcf', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', '37471E71-647E-F9C1-E063-8B11FD0A10DA', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.616804', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.616804');
INSERT INTO public.auth_menu_mpp VALUES ('25e87237-fd40-4c25-87bb-82d201691d85', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', '37471E71-6484-F9C1-E063-8B11FD0A10DA', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.62786', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.62786');
INSERT INTO public.auth_menu_mpp VALUES ('c5ccafb6-4a58-4340-8858-778ae78f1050', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', '579615D9-B9AE-499A-B4D0-535E2707C90A', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.638111', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.638111');
INSERT INTO public.auth_menu_mpp VALUES ('d90c9fcc-ced6-47d4-bc04-2053b625cf38', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', 'cbff0fe6-2b65-475c-a4d6-bc9d014b7beb', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.646801', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.646801');
INSERT INTO public.auth_menu_mpp VALUES ('80029163-2e48-4c79-a1ec-e7b742209a37', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', '374DD370-072A-47DE-9803-6693E0B02FBE', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.658008', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.658008');
INSERT INTO public.auth_menu_mpp VALUES ('db44c567-0ebf-4f43-9944-3987154f896c', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', 'a8900056-e949-4900-a07b-4bbe44f4309c', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.66944', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.66944');
INSERT INTO public.auth_menu_mpp VALUES ('9789f6de-d7d2-426d-aa4a-95ae07fc0b27', 'c327e001-ac64-48c0-ba6d-0f67b0fbcd56', 'a97b1f1b-1d4b-4d03-aced-3a6e3c0e0816', 'N', 'N', 'Y', 'N', 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.684526', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:44:41.684526');
INSERT INTO public.auth_menu_mpp VALUES ('2597e98a-ece2-4fa9-961f-1d3b731ac9c7', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '37471E71-647B-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:27:39.439712');
INSERT INTO public.auth_menu_mpp VALUES ('335c483c-db12-4751-bc23-cd63f3f988eb', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '385BACF9-AF2C-1F8E-E063-8B11FD0AB6F1', 'Y', 'N', 'n', 'n', 'n', 'n', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:20:13.167803');
INSERT INTO public.auth_menu_mpp VALUES ('df3d5c36-7a27-4070-8897-a8c3f03b3bbc', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '385BACF9-AF2C-1F8E-E063-8B11FD0AB6F1', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.174122', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.174122');
INSERT INTO public.auth_menu_mpp VALUES ('17b6d041-74c3-4958-b64d-7eae698b3453', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', 'bcdb914c-9579-4d97-846f-d4f0c074cfbd', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.199057', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.199057');
INSERT INTO public.auth_menu_mpp VALUES ('af40bb09-f94f-4050-ac10-57ed1aa67b1f', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '37471E71-647A-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.214858', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.214858');
INSERT INTO public.auth_menu_mpp VALUES ('9007d338-7dc1-437a-be1b-d6e569661c20', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '37471E71-647B-F9C1-E063-8B11FD0A10DA', 'N', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.223149', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.223149');
INSERT INTO public.auth_menu_mpp VALUES ('fd9a1a92-7808-42ac-b975-821f4b3407c8', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '37471E71-647C-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.233989', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.233989');
INSERT INTO public.auth_menu_mpp VALUES ('f4a85325-5de6-4d8a-ab69-52b7acde5c6e', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '37471E71-647D-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.243752', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.243752');
INSERT INTO public.auth_menu_mpp VALUES ('0346cc9d-c278-4eb3-b6d0-02f87a37e074', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '37471E71-647E-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.25187', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.25187');
INSERT INTO public.auth_menu_mpp VALUES ('3742ebbd-c8d0-451b-b606-ba61f2d4051a', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '37471E71-6483-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.379561', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.379561');
INSERT INTO public.auth_menu_mpp VALUES ('e15db13e-234d-42c0-aca0-a16709d534c2', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '37471E71-6484-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.391473', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.391473');
INSERT INTO public.auth_menu_mpp VALUES ('6a351c4f-cfb7-4635-b09d-6d0a69871146', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '579615D9-B9AE-499A-B4D0-535E2707C90A', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.399273', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.399273');
INSERT INTO public.auth_menu_mpp VALUES ('0a42fccf-1589-434a-984b-5b46c0150a98', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '37471E71-647A-F9C1-E063-8B11FD0A10DA', 'Y', 'n', 'n', 'n', 'n', 'n', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575');
INSERT INTO public.auth_menu_mpp VALUES ('1061d3fc-a032-4ead-8207-c7bcf052e8d6', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '37471E71-6483-F9C1-E063-8B11FD0A10DA', 'Y', 'n', 'n', 'n', 'n', 'n', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575');
INSERT INTO public.auth_menu_mpp VALUES ('c7ae8bd2-1a2f-4e60-9115-292c38e6ca85', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', 'cbff0fe6-2b65-475c-a4d6-bc9d014b7beb', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.524763', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.524763');
INSERT INTO public.auth_menu_mpp VALUES ('d38d0242-6918-48c2-ada3-1d9c62322958', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '377f4465-7033-406d-bed5-b08b34f75b77', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.537747', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.537747');
INSERT INTO public.auth_menu_mpp VALUES ('8a928fcb-82e2-4fb9-bf5b-9ef77f853cf3', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '37471E71-649A-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.547795', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.547795');
INSERT INTO public.auth_menu_mpp VALUES ('e661ce27-1c65-4aa9-82b1-385b25cc174f', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', '374DD370-072A-47DE-9803-6693E0B02FBE', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.555572', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.555572');
INSERT INTO public.auth_menu_mpp VALUES ('16560b00-730e-46e7-b92a-48394a627507', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', 'a8900056-e949-4900-a07b-4bbe44f4309c', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.563208', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.563208');
INSERT INTO public.auth_menu_mpp VALUES ('6944dae1-7fad-4382-937a-1d97fa73965b', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', 'CE0D0492-3E24-4CC8-9116-F019E374A0F9', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.690635', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.690635');
INSERT INTO public.auth_menu_mpp VALUES ('9f005255-b043-4670-b365-0ab48ccb0088', '27c6a2f0-a5d5-4161-8c2a-a9a0f53a3b0a', 'a97b1f1b-1d4b-4d03-aced-3a6e3c0e0816', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.702831', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:58.702831');
INSERT INTO public.auth_menu_mpp VALUES ('c00c5a6f-6011-485b-82c7-0e3afd01a713', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '37471E71-647C-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:13:07.261655');
INSERT INTO public.auth_menu_mpp VALUES ('ad8ac55e-2590-4507-9d4c-e9ed0c76dd4b', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '37471E71-647D-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:13:07.271676');
INSERT INTO public.auth_menu_mpp VALUES ('0ba3e196-0204-44c0-bfae-be743e55ba9c', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '37471E71-6484-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:13:07.285235');
INSERT INTO public.auth_menu_mpp VALUES ('09524206-9de9-40ca-9ffb-d37ef23cab95', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 'cbff0fe6-2b65-475c-a4d6-bc9d014b7beb', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:13:07.297165');
INSERT INTO public.auth_menu_mpp VALUES ('ddddc329-3b24-4144-bd8c-52129f29c5d5', '49d37319-73e9-4eef-8e95-031abc70d60b', '37471E71-647B-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'N', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.920587', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.353322');
INSERT INTO public.auth_menu_mpp VALUES ('5821dc04-7332-4b99-acdb-5a7ae417daeb', '49d37319-73e9-4eef-8e95-031abc70d60b', '37471E71-647C-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.934314', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.360804');
INSERT INTO public.auth_menu_mpp VALUES ('7849e42f-c778-4a36-b4c6-37ae85b67b13', '49d37319-73e9-4eef-8e95-031abc70d60b', '37471E71-647D-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.946078', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.367114');
INSERT INTO public.auth_menu_mpp VALUES ('4c942f1e-08f7-4334-a740-cc6a322791c6', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 'D10640DE-B42A-411C-8F14-F84B2488CDC4', 'Y', 'n', 'n', 'n', 'n', 'n', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575');
INSERT INTO public.auth_menu_mpp VALUES ('ae8fcd01-8714-4407-9d97-4ae99d33ab43', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '37471E71-649A-F9C1-E063-8B11FD0A10DA', 'Y', 'n', 'n', 'n', 'n', 'n', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575');
INSERT INTO public.auth_menu_mpp VALUES ('c312d6ae-c242-499c-87fb-1a9d44d61697', '49d37319-73e9-4eef-8e95-031abc70d60b', 'cbff0fe6-2b65-475c-a4d6-bc9d014b7beb', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.988229', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.397692');
INSERT INTO public.auth_menu_mpp VALUES ('af518884-6005-4e2f-8308-26b2fb86f5de', '49d37319-73e9-4eef-8e95-031abc70d60b', '37471E71-6483-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.9629', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:35:01.501567');
INSERT INTO public.auth_menu_mpp VALUES ('9e8e6bcb-66f3-4718-a175-92ac1729025e', '49d37319-73e9-4eef-8e95-031abc70d60b', '37471E71-647E-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.954472', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.37424');
INSERT INTO public.auth_menu_mpp VALUES ('d1d82872-9e6a-434c-a2db-de0dbfac7f55', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '37471E71-647E-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:13:07.278779');
INSERT INTO public.auth_menu_mpp VALUES ('f9dd350a-e3a9-42c6-9c05-64a0052d3af8', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '579615D9-B9AE-499A-B4D0-535E2707C90A', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:13:07.291489');
INSERT INTO public.auth_menu_mpp VALUES ('d10b6086-be47-4738-be7a-7ca65a3a7bd0', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '374DD370-072A-47DE-9803-6693E0B02FBE', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:13:07.307097');
INSERT INTO public.auth_menu_mpp VALUES ('6ee10db2-e1d6-4539-8d36-13f41ed5920e', '756d52ce-84d3-473f-a7c0-4491e3b3e736', '579de95c-03b4-4963-969e-e8f5c5967f40', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:00:46.413939', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:00:46.413939');
INSERT INTO public.auth_menu_mpp VALUES ('327d5a86-0299-4acf-b95e-79b440f9d739', '49d37319-73e9-4eef-8e95-031abc70d60b', '37471E71-6484-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.972174', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.381331');
INSERT INTO public.auth_menu_mpp VALUES ('705062f0-9150-4003-918e-08159263a2ef', '49d37319-73e9-4eef-8e95-031abc70d60b', '579615D9-B9AE-499A-B4D0-535E2707C90A', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.980539', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.392011');
INSERT INTO public.auth_menu_mpp VALUES ('f0212612-49fe-4ff6-a050-82f7278c5788', '49d37319-73e9-4eef-8e95-031abc70d60b', '37471E71-649A-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.996663', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:35:01.531263');
INSERT INTO public.auth_menu_mpp VALUES ('06c4ffc4-1fd0-4bd8-ae35-9c4e0a97c8ad', '49d37319-73e9-4eef-8e95-031abc70d60b', '374DD370-072A-47DE-9803-6693E0B02FBE', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:36.007946', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.405155');
INSERT INTO public.auth_menu_mpp VALUES ('c4ad1684-3096-4066-abce-a1a1996a486b', '49d37319-73e9-4eef-8e95-031abc70d60b', 'a8900056-e949-4900-a07b-4bbe44f4309c', 'Y', 'N', 'Y', 'Y', 'Y', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:36.017257', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:36:50.412829');
INSERT INTO public.auth_menu_mpp VALUES ('3978ed40-8e7d-4eb3-9652-78c2a7500152', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 'CE0D0492-3E24-4CC8-9116-F019E374A0F9', 'N', 'N', 'n', 'n', 'n', 'n', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:12:36.813575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:27:39.449691');
INSERT INTO public.auth_menu_mpp VALUES ('4ebe2796-71aa-477e-84e8-e54cabc3eda2', '756d52ce-84d3-473f-a7c0-4491e3b3e736', 'a97b1f1b-1d4b-4d03-aced-3a6e3c0e0816', 'N', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:04:53.291135', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:27:39.456567');
INSERT INTO public.auth_menu_mpp VALUES ('09bac999-684a-4812-af75-a0fe93450b2b', '49d37319-73e9-4eef-8e95-031abc70d60b', '385BACF9-AF2C-1F8E-E063-8B11FD0AB6F1', 'N', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.875592', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:46:53.599749');
INSERT INTO public.auth_menu_mpp VALUES ('643ceb71-7a30-4fe9-a77d-d100566847ad', '49d37319-73e9-4eef-8e95-031abc70d60b', 'CE0D0492-3E24-4CC8-9116-F019E374A0F9', 'N', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:36.025987', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:46:53.603169');
INSERT INTO public.auth_menu_mpp VALUES ('6ec7f137-119d-414b-a44b-284ed4afabf9', '49d37319-73e9-4eef-8e95-031abc70d60b', 'bcdb914c-9579-4d97-846f-d4f0c074cfbd', 'Y', 'N', 'N', 'N', 'N', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.901112', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 10:48:24.818079');
INSERT INTO public.auth_menu_mpp VALUES ('a9849550-07fd-4a65-ab37-02a6aa5617a6', '49d37319-73e9-4eef-8e95-031abc70d60b', '37471E71-647A-F9C1-E063-8B11FD0A10DA', 'Y', 'N', 'N', 'N', 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:35.911526', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:35:01.461327');


--
-- Data for Name: board; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.board VALUES ('0f200289-c0f2-45b0-8143-da8b9b0d15c6', '00', '0000', 'Y', '20251017', NULL, '20251231', NULL, '중요 공지사항입니다2', '이것은 공지사항 내용입니다. 모든 사용자가 확인해주시기 바랍니다.', 'attach-connection-uuid-789', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:55:25.509917', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:25:43.387488');
INSERT INTO public.board VALUES ('bb476447-ba43-4f43-bae4-40ef40d12951', '00', '0000', 'Y', '20251014', NULL, '20251030', NULL, '공지테스트', '공지테스트', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:26:01.275175', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:26:01.275175');
INSERT INTO public.board VALUES ('8bda9e47-3ef9-41ee-82be-ce470c81aecd', '00', '0000', 'Y', '20251013', NULL, '20251106', NULL, '공지테스트2', '<p><span style="font-size:36px"><strong><span class="marker">공지테스트2수정이다</span></strong></span></p>
', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:26:12.961612', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:29:20.033749');
INSERT INTO public.board VALUES ('7495f13a-d28f-4da0-bfb3-29f5ba6f7dad', '00', '0000', 'Y', '20251008', NULL, '20251106', NULL, '공지테스트3', '공지테스트', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:26:37.181092', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:26:37.181092');
INSERT INTO public.board VALUES ('cf8950f1-35db-4ebb-b31d-278f82c67063', '00', '0000', 'Y', '20251017', NULL, '20251231', NULL, '중요 공지사항입니다1', '이것은 공지사항 내용입니다. 모든 사용자가 확인해주시기 바랍니다.', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:55:22.632647', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:55:22.632647');
INSERT INTO public.board VALUES ('2332abce-6b5d-4c93-baef-15d7ba6daf51', '00', '0000', 'Y', '20251017', NULL, '20251231', NULL, '중요 공지사항입니다5', '이것은 공지사항 내용입니다. 모든 사용자가 확인해주시기 바랍니다.', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:55:32.732886', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:55:32.732886');
INSERT INTO public.board VALUES ('59816620-f632-4ede-8c3f-1acbe32da6a6', '00', '0000', 'Y', '20251006', NULL, '20251107', NULL, '테스ㅡㅡㅡ트', '냐냐냐', 'attach-connection-uuid-789', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:13:11.211052', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:25:21.570059');
INSERT INTO public.board VALUES ('10146ce5-a98a-4bd4-af5d-9d5e00d3a2ac', '00', '0000', 'Y', '20251017', NULL, '20251231', NULL, '중요 공지사항입니다3', '이것은 공지사항 내용입니다. 모든 사용자가 확인해주시기 바랍니다.', 'attach-connection-uuid-789', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:55:28.105265', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:25:43.358174');
INSERT INTO public.board VALUES ('26f9b93a-4fed-4c3a-bfbb-0e803b13f34c', '00', '0000', 'Y', '20251006', NULL, '20251031', NULL, '공지테스트4', '공지테스트', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:26:52.04845', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:26:52.04845');
INSERT INTO public.board VALUES ('18facca9-bb2c-4343-a4e0-67c46ff946ad', '00', '0000', 'Y', '20251006', NULL, '20251030', NULL, '공지테스트4', '공지테스트', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:27:13.355484', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:27:13.355484');
INSERT INTO public.board VALUES ('5facea72-84fe-4188-aa59-a80d8bf0248b', '00', '0000', 'Y', '20251020', NULL, '20251031', NULL, '공지테스트7', '공지테스트', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:27:51.530957', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:27:51.530957');
INSERT INTO public.board VALUES ('b1f3548c-c4cc-4896-b94d-9f6fa036e657', '00', '0000', 'Y', '20251017', NULL, '20251231', NULL, '중요 공지사항입니다4', '이것은 공지사항 내용입니다. 모든 사용자가 확인해주시기 바랍니다.', 'attach-connection-uuid-789', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:55:30.693631', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 13:07:00.031033');
INSERT INTO public.board VALUES ('d9cb2a3f-d16a-45d7-b9e9-3fc17e2411f5', '00', '0000', 'Y', '20251007', NULL, '20251030', NULL, '공지ㅇ요', '공지ㅇ요', 'attach-connection-uuid-789', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 13:14:07.316768', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 13:20:53.291213');
INSERT INTO public.board VALUES ('8ccf45f6-2ff1-45c7-ba4b-1ae05b10c248', '00', '0000', 'Y', '20251006', NULL, '20251106', NULL, '공지테스트5', '<p>공지테스트</p>
', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:27:26.021614', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:25:32.523352');
INSERT INTO public.board VALUES ('166e9b82-d2cf-40e4-90d6-a2030ce66d1f', '00', '0000', 'N', '20251015', NULL, '20251030', NULL, '11', '33', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:03:29.563799', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:57:41.383141');
INSERT INTO public.board VALUES ('3815c905-9325-46cd-b591-b8f1fe56a4f2', '00', '0000', 'Y', '20251021', NULL, '20251021', NULL, 'test', '&lt;p&gt;ㅋㅌㅊ&lt;/p&gt;
', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 10:07:31.758359', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 10:57:59.473906');
INSERT INTO public.board VALUES ('0c66770f-c086-4d33-851e-eed2d1459a54', '00', '9999', 'Y', '20251007', NULL, '20251031', NULL, 'test2222', '<p>asdf&lt;/br&gt;</p>

<p>asdf&lt;/br&gt;</p>
', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 09:56:03.186862', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:12:27.256527');
INSERT INTO public.board VALUES ('370aa590-9ef4-429b-a410-db81d9791d0b', '00', '9999', 'Y', '20251020', NULL, '20251023', NULL, '1', '&lt;p&gt;&amp;lt;h1&amp;gt;aaa&amp;lt;/h1&amp;gt;&lt;/p&gt;
', '', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 13:57:35.019467', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:50:25.769683');
INSERT INTO public.board VALUES ('d5ff23b9-89d7-4483-8e7e-572f35fb464a', '00', '9999', 'Y', '20251008', NULL, '20251101', NULL, '공지', '공지', 'attach-connection-uuid-789', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 13:07:25.805168', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:50:25.778925');
INSERT INTO public.board VALUES ('fc438cea-bac0-475f-a92f-64311da2cfc5', '00', '0000', 'Y', '20251022', NULL, '20251031', NULL, '666', '<p>6666</p>
', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:01:59.610446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:01:59.610446');
INSERT INTO public.board VALUES ('e3fab31a-7190-4ec1-944c-bc1a9df8adb9', '00', '0000', 'Y', '20251022', NULL, '20251023', NULL, '테스트11', '<p>f</p>
', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:16.153682', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:13:10.001136');
INSERT INTO public.board VALUES ('3a38de20-32b6-448d-b91f-8f10b6572667', '00', '0000', 'Y', '20251014', NULL, '20251030', NULL, '공지테스트8', '<p>&lt;p&gt;02&lt;/p&gt;</p>
', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:30:20.834867', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:22:58.800121');
INSERT INTO public.board VALUES ('d69abd76-6747-4394-a87f-27e5c370266d', '00', '0000', 'Y', '20251006', NULL, '20251030', NULL, '공지', '<p>공지 %&amp;&amp;&amp;</p>
', '', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:33:15.048731', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:03:26.823414');
INSERT INTO public.board VALUES ('8a8877ee-e104-4a7b-9a61-81fb662e1825', '00', '0000', 'Y', '20251022', NULL, '20251031', NULL, '213', '<p>123</p>

<p>gg</p>
', '', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:23:36.814026', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:03:26.844566');
INSERT INTO public.board VALUES ('f5a2ab46-0299-48d5-956d-596cba37e3ba', '00', '0000', 'Y', '20250929', NULL, '20251106', NULL, '공지테스트6ㅇ', '<p>공지테스트ㅇㅇㅇㅇ</p>
', 'attach-connection-uuid-789', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:27:40.132388', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:31:28.819814');
INSERT INTO public.board VALUES ('07d2de05-a421-4ba1-ad31-fa3a1b97b74b', '00', '0000', 'Y', '20251014', NULL, '20251108', NULL, 'Escape test 1', '<h2 style="margin-left:40px"><span style="font-size:72px">ㅎ<span class="marker">ㅇ</span>ㅀ</span>asdf&lt;/br&gt;</h2>

<h3 style="margin-left:40px">asdf&lt;/br&gt;</h3>

<p style="margin-left:40px"><q>ㅁㄴㅇ</q></p>

<ol>
	<li>
	<p style="margin-left:40px">5</p>
	</li>
	<li>5</li>
	<li>6</li>
	<li>6</li>
	<li>4357</li>
	<li><span style="background-color:#27ae60">345</span>534<span style="background-color:#27ae60"><span style="color:#3498db">645</span><span style="color:#8e44ad">4567567</span></span><span style="background-color:#27ae60"><span style="color:#8e44ad">&rArr;</span></span>
	<hr />
	<hr />
	<hr />
	<hr />
	<hr />
	<blockquote>
	<table border="1" cellpadding="1" cellspacing="1" style="width:500px">
		<tbody>
			<tr>
				<td>54</td>
				<td>&nbsp;</td>
			</tr>
			<tr>
				<td>&nbsp;</td>
				<td>6</td>
			</tr>
			<tr>
				<td>7</td>
				<td>4</td>
			</tr>
		</tbody>
	</table>
	</blockquote>
	</li>
</ol>

<p>ㄴㄴ<span style="font-family:Comic Sans MS,cursive">그래도이건좋다</span>&nbsp;</p>

<blockquote>
<p>ㅎㅇㅀasdf&lt;/br&gt;</p>
</blockquote>

<blockquote>
<hr />
<p>&nbsp;</p>
</blockquote>
', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 09:52:22.164807', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:23:53.975611');


--
-- Data for Name: comm_cd_dtl; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.comm_cd_dtl VALUES ('d26e39c9-ffb0-44b7-ba85-362d8120d0c7', '90e82c9d-677c-4b3a-b5d3-03f0bb8aab4d', 'U', '사용 가능', '', '', '', '', '', '', '', '', '', '', '', 1, 'N', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:04:41.298', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:04:41.298');
INSERT INTO public.comm_cd_dtl VALUES ('fb16b5c4-469f-4efe-89df-38e39c91fb46', '90e82c9d-677c-4b3a-b5d3-03f0bb8aab4d', 'X', '사용 불가', '', '', '', '', '', '', '', '', '', '', '', 2, 'N', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:04:52.519', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:04:52.519');
INSERT INTO public.comm_cd_dtl VALUES ('343d6d88-4f9a-4f86-a0a6-ceb7ccc331e2', 'b236ddc5-b0f1-4475-ad2e-618e283b8f4b', 'NAVER', 'naver.com', '', '', '', '', '', '', '', '', '', '', '', 2, 'N', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:06:44.197', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:30:47.389');
INSERT INTO public.comm_cd_dtl VALUES ('0d069fe0-8630-46e6-87cc-3f87d919f6ea', 'b236ddc5-b0f1-4475-ad2e-618e283b8f4b', 'DAUM', 'daum.net', '', '', '', '', '', '', '', '', '', '', '', 3, 'N', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:07:23.191', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:30:55.818');
INSERT INTO public.comm_cd_dtl VALUES ('f75fbef8-a124-4d0d-a6f0-08d11d67450f', 'b236ddc5-b0f1-4475-ad2e-618e283b8f4b', 'ALL', '직접 입력', '', '', '', '', '', '', '', '', '', '', '', 1, 'N', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:05:53.426', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:31:04.526');
INSERT INTO public.comm_cd_dtl VALUES ('cec628ad-1717-4896-9768-d4d194a89a87', 'cdffc4de-3276-4bf1-85f2-82c7c8460599', '010', 'PG사', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:07:46.631869', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:07:46.631869');
INSERT INTO public.comm_cd_dtl VALUES ('4d1a482f-6993-4e8b-8f09-752d9753c56e', 'cdffc4de-3276-4bf1-85f2-82c7c8460599', '020', 'A사', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:08:08.510433', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:08:08.510433');
INSERT INTO public.comm_cd_dtl VALUES ('1928fa92-564b-414f-ac67-7424eb968ff8', 'cdffc4de-3276-4bf1-85f2-82c7c8460599', '030', 'B사', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:08:14.111796', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:08:14.111796');
INSERT INTO public.comm_cd_dtl VALUES ('45e5357e-c12d-49d0-b031-e9838eeba598', '92c4c133-c4b3-445b-84ee-d2a7ec74345b', '010', '일반', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:11:20.005856', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:11:20.005856');
INSERT INTO public.comm_cd_dtl VALUES ('7cdad6f7-8298-4086-a48e-b1acd6413458', '92c4c133-c4b3-445b-84ee-d2a7ec74345b', '020', '신용카드', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:11:34.402217', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:11:34.402217');
INSERT INTO public.comm_cd_dtl VALUES ('0187363f-a0e4-4447-89b2-826e2f69cf5c', '92c4c133-c4b3-445b-84ee-d2a7ec74345b', '030', '계좌이체', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:11:41.616128', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:11:41.616128');
INSERT INTO public.comm_cd_dtl VALUES ('d544d35f-94bb-4ccd-9c66-dee1dee57e0d', 'c3ee6b57-9b27-4a8a-bd94-d5472ce03e0c', '010', 'PG수수료', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:12:47.588023', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:12:47.588023');
INSERT INTO public.comm_cd_dtl VALUES ('45b09f9c-9f77-46e2-8e46-36be31ac19ea', '18908dcc-353e-4c19-b089-368244a80664', '010', '최저수수료', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:14:47.525026', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:14:47.525026');
INSERT INTO public.comm_cd_dtl VALUES ('a4ba3a08-5d62-47a3-8cc3-63972339d135', '18908dcc-353e-4c19-b089-368244a80664', '030', '건당수수료', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:15:15.553108', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:15:15.553108');
INSERT INTO public.comm_cd_dtl VALUES ('14706b85-7bcd-4bc8-bc44-0ebc3ce63972', '18908dcc-353e-4c19-b089-368244a80664', '040', '수수료율+최저수수료', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:15:35.148787', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:15:35.148787');
INSERT INTO public.comm_cd_dtl VALUES ('fc0e43d3-0233-436a-91da-f1d2e69c5ea9', '18908dcc-353e-4c19-b089-368244a80664', '020', '수수료율', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:15:04.082823', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:15:04.082823');
INSERT INTO public.comm_cd_dtl VALUES ('f3f405c2-9dbd-485f-b713-d54e6095c9e9', '2444a518-f2aa-4234-a77d-84cf0c6528e3', 'C', '등록', '', '', '', '', '', '', '', '', '', '', '', 0, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:29:55.252429', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:29:55.252429');
INSERT INTO public.comm_cd_dtl VALUES ('70c31ab3-0a0c-4491-8326-03938bce48d4', '2444a518-f2aa-4234-a77d-84cf0c6528e3', 'U', '변경', '', '', '', '', '', '', '', '', '', '', '', 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:30:06.260652', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:30:06.260652');
INSERT INTO public.comm_cd_dtl VALUES ('90479a30-8744-404c-adee-2563bbe8adbb', '743ffc44-ace8-4f15-9da6-1a53567928f6', '010', '구분1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:37:56.986329', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:37:56.986329');
INSERT INTO public.comm_cd_dtl VALUES ('e725485c-6a07-44c0-a27a-8e351bde0c6b', '743ffc44-ace8-4f15-9da6-1a53567928f6', '020', '구분2', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:38:35.743358', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:38:35.743358');
INSERT INTO public.comm_cd_dtl VALUES ('e148b362-7ffa-4d02-94fe-3fbfaa5d92ba', '743ffc44-ace8-4f15-9da6-1a53567928f6', '030', '구분3', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:38:39.466241', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:38:39.466241');
INSERT INTO public.comm_cd_dtl VALUES ('ab295640-d6be-4b50-a1ce-835198a97606', '35ba1eb7-95ae-4040-8948-67e6305d0e82', '020', '업체구분코드020', '', '', '', '', '', '', '', '', '', '', '', 2, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 16:51:47.961084', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:49:45.330484');
INSERT INTO public.comm_cd_dtl VALUES ('f8c6a6d0-8506-4b2f-8766-57b19883b4cd', '35ba1eb7-95ae-4040-8948-67e6305d0e82', 'TEST', 'ㅇㅇㅇdㅋㅋ', 'ㅇㅇ', '', '', '', '', '', '', '', '', '', '', 4, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 15:21:54.299337', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 17:29:04.419115');
INSERT INTO public.comm_cd_dtl VALUES ('0af9ae0c-55db-4202-9d65-120ae27cb8b7', '0642a356-993f-4d88-89a1-f2cda998205e', 'TEST1', 'T1', '', '', '', '', '', '', '', '', '', '', '', 1, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 17:31:41.627346', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:23:59.870248');
INSERT INTO public.comm_cd_dtl VALUES ('920ea4e0-6d41-43bf-8b43-9dc3cf0ab3be', '35ba1eb7-95ae-4040-8948-67e6305d0e82', '030', '업체구분코드030', '', '', '', '', '', '', '', '', '', '', '', 3, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 16:51:52.81324', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:49:49.454542');
INSERT INTO public.comm_cd_dtl VALUES ('70104f38-50d1-4abf-ab0d-fccdf9f9ada9', '35ba1eb7-95ae-4040-8948-67e6305d0e82', '010', '업체구분코드010', '', '', '', '', '', '', '', '', '', '', '', 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 16:51:42.628337', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:49:36.33586');
INSERT INTO public.comm_cd_dtl VALUES ('bda4a542-1749-4d88-ada8-8e7dbfd32c05', '086da6b1-c7d2-474d-9191-1c1121dc480e', 'TEST_3', '공통_3', '', '', '', '', '', '', '', '', '', '', '', 1, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:22:44.642918', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:40:38.217402');
INSERT INTO public.comm_cd_dtl VALUES ('4e297111-d8f1-46a3-9e9b-673afa022947', '086da6b1-c7d2-474d-9191-1c1121dc480e', 'TEST_2', '공통_2', '설명2225', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 0, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:47:09.45422', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:40:38.233421');
INSERT INTO public.comm_cd_dtl VALUES ('a3548a6c-583a-4de9-a210-afe4a77aebc8', '0642a356-993f-4d88-89a1-f2cda998205e', 'TEST2', 'TEST_2', '', '1', '3', '1Q', '3', '', '3', '', '', '', '', 2, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 17:31:56.424252', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:23:59.870248');
INSERT INTO public.comm_cd_dtl VALUES ('d9681b0f-6fca-425e-9f0e-511f252ae4fc', '9e0c9ffb-2b66-47a3-a7fe-bab77c89d0ec', '457', '45457', '', '', '', '', '', '', '', '', '', '', '', 1, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:20:55.078971', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:23:01.989133');
INSERT INTO public.comm_cd_dtl VALUES ('d9c03c73-adfb-41da-8bc1-3aada5e334be', '9e0c9ffb-2b66-47a3-a7fe-bab77c89d0ec', '2525', '2525', '', '', '', '', '', '', '', '', '', '', '', 3, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:23:50.995468', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:23:01.989133');
INSERT INTO public.comm_cd_dtl VALUES ('8919cc8c-4a36-414e-9b41-056f2689e17a', '2444a518-f2aa-4234-a77d-84cf0c6528e3', 'D', '삭제', '', '', '', '', '', '', '', '', '', '', '', 2, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:35:22.469639', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:35:58.765103');
INSERT INTO public.comm_cd_dtl VALUES ('a6ad8cec-6fc8-4ffb-9aed-3248903e574b', 'emptyMsg', '8', '8', '', '', '', '', '', '', '', '', '', '', '', 8, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:42:38.559903', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:42:38.559903');
INSERT INTO public.comm_cd_dtl VALUES ('2a9226f6-e50f-4986-bea4-6f275bda8417', '9e0c9ffb-2b66-47a3-a7fe-bab77c89d0ec', '567', '567', '', '', '', '', '', '', '', '', '', '', '', 2, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:20:45.105947', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:23:01.989133');
INSERT INTO public.comm_cd_dtl VALUES ('876c63c6-b45d-4332-92df-5b16b9354651', '9e0c9ffb-2b66-47a3-a7fe-bab77c89d0ec', '33', '44', '', '', '', '', '', '', '', '', '', '', '', 99, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:53:21.835252', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:23:01.989133');
INSERT INTO public.comm_cd_dtl VALUES ('f22f5319-a3d4-4daa-870d-8c2f14f7954e', '086da6b1-c7d2-474d-9191-1c1121dc480e', '678', '678', '', '', '', '', '', '', '', '', '', '', '', 2, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:04.698391', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:19:19.179293');
INSERT INTO public.comm_cd_dtl VALUES ('0e64a75d-f3ad-41c2-9bcf-d37d4983016a', 'f43a6274-6acc-484a-a577-52e72283bafa', '123', '123', '', '', '', '', '', '', '', '', '', '', '', 0, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:40:46.728265', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:33:39.181013');
INSERT INTO public.comm_cd_dtl VALUES ('007ffa9b-cf04-469f-86b1-16d37c167db3', 'f43a6274-6acc-484a-a577-52e72283bafa', '1234', '123', '', '', '', '', '', '', '', '', '', '', '', 1, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:41:10.066683', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:33:39.185474');


--
-- Data for Name: comm_cd_mst; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.comm_cd_mst VALUES ('90e82c9d-677c-4b3a-b5d3-03f0bb8aab4d', 'ADMIN_STAT_CD', '관리자상태코드', '관리자상태코드', '', '', '', '', '', '', '', '', '', '', 1, 'N', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:03:41.847', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:03:41.847');
INSERT INTO public.comm_cd_mst VALUES ('b236ddc5-b0f1-4475-ad2e-618e283b8f4b', 'EMAIL_REG_TYPE_CD', '이메일등록구분코드', '이메일등록구분코드', '', '', '', '', '', '', '', '', '', '', 1, 'N', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:05:26.121', '4522a6f1-88fa-432a-959f-63de4950b099', '2025-08-19 11:05:26.121');
INSERT INTO public.comm_cd_mst VALUES ('cdffc4de-3276-4bf1-85f2-82c7c8460599', 'PAY_METHOD_TYP_CD', '결제수단구분코드', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:07:25.626088', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:07:25.626088');
INSERT INTO public.comm_cd_mst VALUES ('92c4c133-c4b3-445b-84ee-d2a7ec74345b', 'PAY_METHOD_CD', '결제수단코드', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:10:56.487877', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:10:56.487877');
INSERT INTO public.comm_cd_mst VALUES ('18908dcc-353e-4c19-b089-368244a80664', 'FEE_AMT_TYP_CD', '수수료금액구분코드', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:14:08.849667', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:14:08.849667');
INSERT INTO public.comm_cd_mst VALUES ('2444a518-f2aa-4234-a77d-84cf0c6528e3', 'CHANGE_TYP_CD', '변경구분코드', '', '', '', '', '', '', '', '', '', '', '', 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:29:28.905161', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:29:28.905161');
INSERT INTO public.comm_cd_mst VALUES ('743ffc44-ace8-4f15-9da6-1a53567928f6', 'FAQ_CTGRY_CD', 'FAQ카테고리고분코드', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:37:24.025575', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:37:24.025575');
INSERT INTO public.comm_cd_mst VALUES ('0642a356-993f-4d88-89a1-f2cda998205e', 'MASTER_TEST_C', 'AAA', 'ㅇㅇ', '', '', '', '', '', '', '', '', '', '', 1, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 17:31:23.199931', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:52:04.673028');
INSERT INTO public.comm_cd_mst VALUES ('35ba1eb7-95ae-4040-8948-67e6305d0e82', 'COMPANY_TYP_CD', '업체구분코드', '', '', '', '', '', '', '', '', '', '', '', 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 16:48:27.77164', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:12:02.794258');
INSERT INTO public.comm_cd_mst VALUES ('f43a6274-6acc-484a-a577-52e72283bafa', 'TEST_CD_12', '테스트 코드 12', '1112', '12', '12', '12', '12', '12', '12', '12', '12', '12', '12', 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:23:35.96038', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:19:19.175257');
INSERT INTO public.comm_cd_mst VALUES ('086da6b1-c7d2-474d-9191-1c1121dc480e', 'TEST_MST_1', '테스트 마스터', '설명1234', '속성값1_1', '속성값2_1', '속성값3_1', '속성값4_1', '속성값5_1', '속성값6_1', '속성값7_1', '속성값8_1', '속성값9_1', '속성값0_1', 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:46:08.705584', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:19:19.193074');
INSERT INTO public.comm_cd_mst VALUES ('c3ee6b57-9b27-4a8a-bd94-d5472ce03e0c', 'FEE_TYP_CD', '수수료구분코드', '', '', '', '', '', '', '', '', '', '', '', 1, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-16 17:12:31.738478', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:28.144362');
INSERT INTO public.comm_cd_mst VALUES ('9e0c9ffb-2b66-47a3-a7fe-bab77c89d0ec', 'TESTCASE', '테스트ㅇ', '', '', '', '', '', '', '', '', '', '', '', 1, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 15:12:40.925032', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:23:02.003604');


--
-- Data for Name: company_his; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.company_his VALUES ('5ed1d680-8859-4138-95c5-47503fa00368', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '2', '2', '2', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '2', '2', NULL, '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:26.252627');
INSERT INTO public.company_his VALUES ('4cd964b2-b6b1-4fe6-95af-f5a47dbdf557', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '2', '2', '2', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '2', '2', NULL, '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:35.520647');
INSERT INTO public.company_his VALUES ('8cd1cbc9-f32d-4ef2-b9f0-25ec0bede27f', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '2', '2', '2', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '2', '2', NULL, '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:36.299886');
INSERT INTO public.company_his VALUES ('04c5aa33-73ae-42b5-9fed-8a5317082fe7', 'C', '4be76081-4ce3-41f2-ac87-c9e08d0cf511', '2', '2', '2', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '2', '2', NULL, '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535');
INSERT INTO public.company_his VALUES ('aa933634-7dfe-4258-bfba-5f6852e3bae4', 'U', '4be76081-4ce3-41f2-ac87-c9e08d0cf511', '3', '4', '5', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '2', '2', NULL, '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:53:08.667358');
INSERT INTO public.company_his VALUES ('b1312b92-561c-4a54-a085-d768613d055a', 'U', '4be76081-4ce3-41f2-ac87-c9e08d0cf511', '3', '4', '5', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '2', '2', NULL, '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:10:31.006024');
INSERT INTO public.company_his VALUES ('cf8b1564-f822-4bca-bbed-13c3e3279e13', 'U', '4be76081-4ce3-41f2-ac87-c9e08d0cf511', '3', '4', '5', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '2', '2', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:25:57.921652');
INSERT INTO public.company_his VALUES ('08d0f439-86af-4509-8e22-fb34bee85626', 'C', '503a65f4-73b9-476e-9831-23a8982dd62b', '030', '1', '2', '5', '6', NULL, NULL, '4', '3', '', '', '', '20251015', '20251028', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:44:58.123321', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:44:58.123321');
INSERT INTO public.company_his VALUES ('971d09ca-c055-4ace-987d-2554c14d0936', 'U', '503a65f4-73b9-476e-9831-23a8982dd62b', '030', '1', '2', '5', '6', NULL, NULL, '4', '3', '59259', '전라남도 강진군 칠량면 구로길 80 ', '123', '20251015', '20251028', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:44:58.123321', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:57:04.58795');
INSERT INTO public.company_his VALUES ('f67cf3ae-b463-4fce-b157-feef49ced05b', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '20251001', '20251016', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:12:20.174028');
INSERT INTO public.company_his VALUES ('c908a111-af74-40a0-b61f-b3331dbf47f1', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체', '2', '2', NULL, NULL, '2', '010-123-5678', '2', '2', '2', '20251001', '20251016', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:18:59.150961');
INSERT INTO public.company_his VALUES ('1110eb23-d483-4c36-b84c-b781b233448a', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체', '2', '2', NULL, NULL, '홍길동', '010-123-5678', '2', '2', '2', '20251001', '20251016', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:19:14.777309');
INSERT INTO public.company_his VALUES ('15375101-e7d8-448e-9ab4-8f3b27baa910', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체', '100-01-56485', '2', NULL, NULL, '홍길동', '010-123-5678', '2', '2', '2', '20251001', '20251016', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:19:32.095705');
INSERT INTO public.company_his VALUES ('86aefe98-cf85-43f4-bb9e-01b53981fea9', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체', '100-01-56485', '2', NULL, NULL, '홍길동', '010-123-5678', '59259', '전라남도 강진군 칠량면 구로길 9-20 ', '123', '20251001', '20251016', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:19:46.255683');
INSERT INTO public.company_his VALUES ('584aaa5c-d58c-4a4f-a83f-414dc2aa3da6', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체', '100-01-56485', '2', NULL, NULL, '홍길동', '010-123-5678', '59259', '전라남도 강진군 칠량면 구로길 9-20 ', '상세 주소', '20251001', '20251016', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:20:04.782529');
INSERT INTO public.company_his VALUES ('fefc9ebc-ac8c-4c0a-95e2-805498d20dd1', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체', '100-01-56485', '', NULL, NULL, '홍길동', '010-123-5678', '59259', '전라남도 강진군 칠량면 구로길 9-20 ', '상세 주소', '20251001', '20251016', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:20:12.098857');
INSERT INTO public.company_his VALUES ('fb7f9769-27ea-427b-b9a7-6a7432d56854', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체', '100-01-56485', '', NULL, NULL, '홍길동', '010-123-5678', '59259', '전라남도 강진군 칠량면 구로길 9-20 ', '상세 주소1', '20251001', '20251016', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:20:20.605604');
INSERT INTO public.company_his VALUES ('2e9abe1b-43b9-4511-8b22-88b9c06f6127', 'U', '4be76081-4ce3-41f2-ac87-c9e08d0cf511', '3', '4', '5', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '2', '2', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 17:47:07.731151');
INSERT INTO public.company_his VALUES ('2f9de6d4-7034-4c7c-8b6c-4abdd4828da4', 'U', '678022f3-3add-433e-a7d8-b7f2ac510082', '010', 'SGGINC', '신세계INC', '123-04-12345', '', NULL, NULL, '쓱', '010-1234-5678', '', '', '', '20251001', '20251108', 'N', 'TEST', '2025-10-17 10:45:39.759086', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:35:52.964838');
INSERT INTO public.company_his VALUES ('f46c5abe-c283-42c3-908b-535cff891007', 'C', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', '010', 'CC00101', '테스트업체00101', '1', '1', NULL, NULL, '1', '1', '', '', '', '20251001', '20251031', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:00:41.628876', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:00:41.628876');
INSERT INTO public.company_his VALUES ('86f78971-874b-46ab-8fc3-5a5d30030acc', 'U', '503a65f4-73b9-476e-9831-23a8982dd62b', '030', '1', '2', '5', '6', NULL, NULL, '4', '3', '59259', '전라남도 강진군 칠량면 구로길 80 ', '123', '20251015', '20251028', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:44:58.123321', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:12:24.069078');
INSERT INTO public.company_his VALUES ('05df45f1-964d-4029-8ec1-8bd1bc48d752', 'U', '4be76081-4ce3-41f2-ac87-c9e08d0cf511', '020', '4', '5', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '20251021', '20251106', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:49:03.842329');
INSERT INTO public.company_his VALUES ('83b74de9-c388-4004-945f-2d8554cd88aa', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D', '(주)테스트업체01', '100-01-56485', '', NULL, NULL, '홍길동', '010-123-5678', '05113', '서울특별시 광진구 뚝섬로64길 34 (자양동, 스타필드 리버뷰Ⅰ)', 'B동 501호', '20250916', '20251114', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:53:46.768954');
INSERT INTO public.company_his VALUES ('2ed9bcd6-9806-4305-98e6-8244c4cd5c5e', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '010', 'F122A324D1', '(주)테스트업체01', '100-01-56485', '', NULL, NULL, '홍길동', '010-123-5678', '05113', '서울특별시 광진구 뚝섬로64길 34 (자양동, 스타필드 리버뷰Ⅰ)', 'B동 501호', '20250916', '20251114', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:53:53.627666');
INSERT INTO public.company_his VALUES ('3cfa180d-2e53-484d-8972-575f2a7c18ad', 'U', '5ae2a437-cd9e-4685-98a7-a1d783d16669', '020', 'F122A324D1', '(주)테스트업체01', '100-01-56485', '', NULL, NULL, '홍길동', '010-123-5678', '05113', '서울특별시 광진구 뚝섬로64길 34 (자양동, 스타필드 리버뷰Ⅰ)', 'B동 501호', '20250916', '20251114', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:53:58.140539');
INSERT INTO public.company_his VALUES ('7a89f257-a6e6-4bfe-bbf8-a4b83565b339', 'C', 'b4ab1744-a533-426d-91a6-417334b06541', '010', '11', '2223', '33', '', NULL, NULL, '2134', '34', '', '', '', '20251023', '20261001', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:57:40.13335', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:57:40.13335');
INSERT INTO public.company_his VALUES ('ab1c291a-e02b-491b-b288-8e994e89d668', 'U', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', '010', 'CC00101', '테스트업체00101', '1', '1', NULL, NULL, '1', '1', '234', '서울특별시 양천구 234)', '1', '20251001', '20251031', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:00:41.628876', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:05:24.839644');
INSERT INTO public.company_his VALUES ('7e16c9da-6c3d-4aec-95d8-10977d241b5f', 'U', '4be76081-4ce3-41f2-ac87-c9e08d0cf511', '020', '4', '5', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '20250605', '20251106', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:41:45.452072');


--
-- Data for Name: company_mst; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.company_mst VALUES ('5ae2a437-cd9e-4685-98a7-a1d783d16669', '020', 'F122A324D1', '(주)테스트업체01', '100-01-56485', '', NULL, NULL, '홍길동', '010-123-5678', '05113', '서울특별시 광진구 뚝섬로64길 34 (자양동, 스타필드 리버뷰Ⅰ)', 'B동 501호', '20250916', '20251114', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 13:46:34.028068', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:53:58.140539');
INSERT INTO public.company_mst VALUES ('b4ab1744-a533-426d-91a6-417334b06541', '010', '11', '2223', '33', '', NULL, NULL, '2134', '34', '', '', '', '20251023', '20261001', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:57:40.13335', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:57:40.13335');
INSERT INTO public.company_mst VALUES ('d3b068ee-2ccc-4178-a6c3-982ae50ae1bd', '010', 'CC00101', '테스트업체00101', '1', '1', NULL, NULL, '1', '1', '234', '서울특별시 양천구 234)', '1', '20251001', '20251031', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:00:41.628876', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:05:24.839644');
INSERT INTO public.company_mst VALUES ('4be76081-4ce3-41f2-ac87-c9e08d0cf511', '020', '4', '5', '2', '2', NULL, NULL, '2', '2', '2', '2', '2', '20250605', '20251106', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 15:52:55.649535', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:41:45.452072');
INSERT INTO public.company_mst VALUES ('678022f3-3add-433e-a7d8-b7f2ac510082', '010', 'SGGINC', '신세계INC', '123-04-12345', '', NULL, NULL, '쓱', '010-1234-5678', '', '', '', '20251001', '20251108', 'N', 'TEST', '2025-10-17 10:45:39.759086', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:35:52.964838');
INSERT INTO public.company_mst VALUES ('503a65f4-73b9-476e-9831-23a8982dd62b', '030', '1', '2', '5', '6', NULL, NULL, '4', '3', '59259', '전라남도 강진군 칠량면 구로길 80 ', '123', '20251015', '20251028', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-17 16:44:58.123321', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:12:24.069078');


--
-- Data for Name: faq; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.faq VALUES ('bdc9c4eb-53b4-4718-804f-a1a726a1e33a', '030', 'Y', ' 질문5', '
질문
', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:15.721364', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:15.721364');
INSERT INTO public.faq VALUES ('9309e0ac-796a-47f9-b10d-55edf31cdd19', '020', 'Y', '질문6', '질문', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:22.169532', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:22.169532');
INSERT INTO public.faq VALUES ('c8f06379-0157-45a2-aafb-d444b6d85ae4', '020', 'Y', '질문8', '질문', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:34.238616', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:34.238616');
INSERT INTO public.faq VALUES ('97f1ee91-9d6f-4753-9d26-06b86af8ea38', '010', 'Y', '질문?', '질문', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:49:06.707683', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:49:06.707683');
INSERT INTO public.faq VALUES ('3312065b-d962-4235-9d20-ef3771ccdcac', '010', 'Y', '1111 서비스 이용 중 문제가 발생했을 때 어떻게 해야 하나요?', '111 서비스 이용 중 문제가 발생하신 경우 다음과 같은 방법으로 해결하실 수 있습니다:

1. FAQ를 먼저 확인해보세요
2. 고객센터(1588-1234)로 문의하세요
3. 온라인 문의를 통해 접수해주세요

빠른 시일 내에 도움을 드리도록 하겠습니다.', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:52:55.023571', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 11:05:52.70083');
INSERT INTO public.faq VALUES ('e5a5015a-f9b1-4c33-8a3b-0f0888c7483b', '010', 'Y', '질문1', '답변1', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:40:13.293516', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:40:13.293516');
INSERT INTO public.faq VALUES ('ed723734-e082-4f9c-a775-cd5d46916518', '020', 'Y', '질문입니다', '답변입니다', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:39:56.820905', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:40:23.195138');
INSERT INTO public.faq VALUES ('43e93df1-f0ed-4f96-8984-f2022322e7a3', '010', 'Y', '질문1', '질문1', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:40:39.387901', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:40:39.387901');
INSERT INTO public.faq VALUES ('87b92c49-3c9a-4aca-a10c-f2872e0f462c', '020', 'Y', '질문4', '
질문4
', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:04.700412', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:04.700412');
INSERT INTO public.faq VALUES ('fefd4b37-b88c-494d-b4dd-8c504dcf1304', '010', 'Y', '질문2', '질문2', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:40:48.285742', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:10:56.130406');
INSERT INTO public.faq VALUES ('4bc06d5e-3397-43e5-a7f1-6b725d46476f', '010', 'Y', '질문7', '<p>질문스장</p>
', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:41:27.478027', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:38:33.200982');
INSERT INTO public.faq VALUES ('08ddefc5-c8e8-4287-aa90-65cf2055ebef', '010', 'Y', 'ㅇㅇ', '<p>ㅇㅇ</p>
', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:43:28.473223', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:43:37.786754');
INSERT INTO public.faq VALUES ('622e0144-921a-4cd9-aaa7-d45f4d8ceec1', '010', 'Y', '질문1', '<p>123</p>
', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:38:20.518276', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 14:53:31.722524');
INSERT INTO public.faq VALUES ('c01eb345-6801-45a4-91de-1cbd2d8964fa', 'COMMON', 'Y', '44', '444', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:09:34.815769', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:50:19.640359');
INSERT INTO public.faq VALUES ('5079270f-97ff-43f0-8005-1663aa0194d5', 'COMMON', 'Y', '33', '333', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:09:31.890679', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:50:19.662165');
INSERT INTO public.faq VALUES ('077bddd8-7702-461c-b477-3f8ff877d7f7', '010', 'Y', '22', '<p>222</p>
', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:09:29.080681', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:01:13.853394');
INSERT INTO public.faq VALUES ('4994f02a-d755-409d-a763-d9b5bdcacba1', 'COMMON', 'Y', '11', '111', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:09:22.759656', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:01:13.862955');
INSERT INTO public.faq VALUES ('985aad38-5bd5-48ce-8039-2b344e93334a', '', 'Y', '질문3', '질문3', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:40:56.552715', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:10:17.492392');
INSERT INTO public.faq VALUES ('80cbd519-a61b-4d00-94f6-3f965d52976f', '030', 'Y', '질문125125', '<p>본문125125</p>

<p><span style="color:#ffffff"><strong><span style="background-color:#e74c3c">본문125125</span></strong></span></p>

<p>본문125125</p>

<p>본문125125</p>
', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:12:56.566109', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 11:18:59.939577');
INSERT INTO public.faq VALUES ('3141bffa-86af-46b8-9e36-1788c8d98270', '010', 'Y', 'Q1. 서비스 이용 중 문제가 발생했을 때 어떻게 해야 하나요?', '<p>A1. 서비스 이용 중 문제가 발생하신 경우 다음과 같은 방법으로 해결하실 수 있습니다:</p>

<p>1. FAQ를 먼저 확인해보세요</p>

<p>2. 고객센터(1588-1234)로 문의하세요</p>

<p>3. 온라인 문의를 통해 접수해주세요 빠른 시일 내에 도움을 드리도록 하겠습니다.</p>
', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 10:52:23.081044', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 11:19:50.401384');


--
-- Data for Name: fee_his; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.fee_his VALUES ('a602bebf-cf07-4fff-8e1e-47f359a85358', 'U', 'e0167de6-be10-43d9-a219-0b012b154a84', '5ae2a437-cd9e-4685-98a7-a1d783d16669', 33, '3333', '010', '020', '030', '7', 88, 55.002300, '20251121', '99991231', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:18:31.859', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:17:23.073028');
INSERT INTO public.fee_his VALUES ('3f4db16c-c83b-40c0-b2da-baa0de70b1ca', 'U', 'e0167de6-be10-43d9-a219-0b012b154a84', '5ae2a437-cd9e-4685-98a7-a1d783d16669', 33, '3333', '010', '020', '030', '7', 88, 55.002300, '20251121', '99991231', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:18:31.859', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:25:07.356352');
INSERT INTO public.fee_his VALUES ('fc62e0d3-a257-4eed-bea7-b4c8ad21b199', 'U', 'e0167de6-be10-43d9-a219-0b012b154a83', '5ae2a437-cd9e-4685-98a7-a1d783d16669', 33, '3333', '010', '020', '030', '040', 1000, 55.002300, '20251020', '20251120', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:18:31.859', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:25:07.385268');
INSERT INTO public.fee_his VALUES ('a15eb7c4-4340-4ab9-9364-e45cc61be1a9', 'U', 'e0167de6-be10-43d9-a219-0b012b154a84', '5ae2a437-cd9e-4685-98a7-a1d783d16669', 33, '3333', '010', '020', '030', '009', 88, 566.220000, '20251021', '99991231', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:18:31.859', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:25:51.010412');
INSERT INTO public.fee_his VALUES ('565eef57-8462-4dc0-b514-929f58af07c3', 'U', 'e0167de6-be10-43d9-a219-0b012b154a83', '5ae2a437-cd9e-4685-98a7-a1d783d16669', 33, '3333', '010', '020', '030', '040', 1000, 55.002300, '20251020', '20251020', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:18:31.859', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:25:51.045597');
INSERT INTO public.fee_his VALUES ('ebbb1593-2a76-475f-93e9-e2988c58a554', 'C', '9ae7e2d2-ed60-4332-a865-7867b06871cf', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '020', '010', '010', 88, 566.220000, '20251021', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:27:06.028554', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:27:06.028554');
INSERT INTO public.fee_his VALUES ('a38e2d83-276c-4b3d-a867-5336aeb94aa7', 'U', '9ae7e2d2-ed60-4332-a865-7867b06871cf', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '020', '010', '010', 88, 566.220000, '20251022', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:27:06.028554', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:27:35.231536');
INSERT INTO public.fee_his VALUES ('e92ff3e5-6bd4-44a9-bdff-bccb71b385d2', 'C', 'aff592d3-a9f4-4aae-a9e5-addac4cb5564', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '030', '020', '020', NULL, 10.000000, '20251022', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 08:49:31.088284', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 08:49:31.088284');
INSERT INTO public.fee_his VALUES ('1e76aff0-26d5-4b3e-b709-4dfac94c08ec', 'U', '9ae7e2d2-ed60-4332-a865-7867b06871cf', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '020', '010', '010', 88, 566.220000, '20251022', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:27:06.028554', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 17:21:35.747634');
INSERT INTO public.fee_his VALUES ('fed5ee07-3624-47ad-b06f-54bb72eca393', 'U', '9ae7e2d2-ed60-4332-a865-7867b06871cf', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '020', '010', '010', 88, 566.220000, '20251022', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:27:06.028554', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 17:21:36.95047');
INSERT INTO public.fee_his VALUES ('239940dc-d831-4450-891f-257c90be83f7', 'U', '9ae7e2d2-ed60-4332-a865-7867b06871cf', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '020', '010', '010', 88, 566.220000, '20251022', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:27:06.028554', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 17:21:37.928443');
INSERT INTO public.fee_his VALUES ('904ec64b-ab4a-4cb5-a938-49cb1097abf6', 'C', '06d0f75a-2517-4bc8-94aa-44159256e6d5', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '010', '010', '020', NULL, 1.000000, '20251023', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 09:10:17.669074', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 09:10:17.669074');
INSERT INTO public.fee_his VALUES ('d131c1b5-5238-4e9f-9ea8-f0886e53fa24', 'C', '6c46cf8d-68b4-4963-8fc4-881bd66d262b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, NULL, '20251023', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:01:55.461444', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:01:55.461444');
INSERT INTO public.fee_his VALUES ('933246f1-48e1-4012-a743-ecd897875f5a', 'C', '699eb695-830c-4efa-b292-5f5862742f50', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251023', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:08:06.243334', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:08:06.243334');
INSERT INTO public.fee_his VALUES ('b476ed0d-10b9-4990-8d3d-0e73fdf1ec24', 'U', '699eb695-830c-4efa-b292-5f5862742f50', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251023', '20251023', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:08:06.243334', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:31.038931');
INSERT INTO public.fee_his VALUES ('f56b2f7a-bcfd-491a-9bf3-9f9f2ecf3fe8', 'C', 'f385dd45-730c-4556-a567-ce493f0214d8', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251024', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:31.076734', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:31.076734');
INSERT INTO public.fee_his VALUES ('7d26e5e1-488a-46f3-855e-f985f887e3bd', 'U', 'f385dd45-730c-4556-a567-ce493f0214d8', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251024', '20251223', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:31.076734', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:57.642477');
INSERT INTO public.fee_his VALUES ('2f3f32e3-d920-45df-bff4-9c58830541cc', 'C', '74cb887c-7e62-4e71-837b-6b9bc207129b', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251224', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:57.674713', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:57.674713');
INSERT INTO public.fee_his VALUES ('7006ecbc-9296-4679-bc8a-c880d2b569ef', 'U', 'f385dd45-730c-4556-a567-ce493f0214d8', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251024', '20251119', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:31.076734', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:19:14.850296');
INSERT INTO public.fee_his VALUES ('7c75415a-45da-497d-a577-d785d09875b3', 'C', '02f653bd-1b47-4554-86b4-44b8facf7aef', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251120', '20251223', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:19:14.879117', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:19:14.879117');
INSERT INTO public.fee_his VALUES ('83eaa9ec-a7ac-4c70-ba98-6d60c23f5107', 'U', '74cb887c-7e62-4e71-837b-6b9bc207129b', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251224', '20251229', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:57.674713', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:21:19.827371');
INSERT INTO public.fee_his VALUES ('88d4296e-4c72-4c3e-8ce5-9a2b6444bdcb', 'U', '74cb887c-7e62-4e71-837b-6b9bc207129b', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251230', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:57.674713', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:21:19.849157');
INSERT INTO public.fee_his VALUES ('2cbf04cf-c050-4022-8691-7fdd4a58fe50', 'U', '02f653bd-1b47-4554-86b4-44b8facf7aef', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251120', '20251130', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:19:14.879117', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:50:55.785516');
INSERT INTO public.fee_his VALUES ('5be25c32-e7ec-43a0-9358-63dd1ecee3a4', 'C', '343f50a0-8cbd-4a00-a953-16c2e615140e', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251201', '20251229', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:50:55.809311', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:50:55.809311');
INSERT INTO public.fee_his VALUES ('1233306d-cb00-42d6-b9c4-02a4af0cc5b4', 'C', '31f8755d-3d59-4133-abb7-0862bfcf7b01', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:35:24.179262', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:35:24.179262');
INSERT INTO public.fee_his VALUES ('7b7b2964-01d7-4986-ad01-9cc2db48c1e4', 'C', 'ac28e4cf-b8de-4c49-9927-fb6814f42fe7', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.498558', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.498558');
INSERT INTO public.fee_his VALUES ('b7e18788-8fbe-4f3f-b41a-937189bed73c', 'C', 'e35d3432-4242-4cb2-806f-724fffaa0f0c', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.559577', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.559577');
INSERT INTO public.fee_his VALUES ('803f7b24-b9ef-4932-8415-0173068ba4b2', 'C', '4cce81d6-8aef-48a4-8daa-3ad25649ab20', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.61466', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.61466');
INSERT INTO public.fee_his VALUES ('31042cfa-a2f8-4b1e-883d-ab9004970516', 'C', '148ebd72-886a-4a43-a8a7-88bb65c65b01', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.65033', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.65033');
INSERT INTO public.fee_his VALUES ('a5bd7ef5-32d0-4681-b159-633f07b0d86a', 'C', '9c532ab5-1000-4740-8339-aefd4f1bb5f7', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.68196', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:51:40.68196');
INSERT INTO public.fee_his VALUES ('a9753d29-f6a6-4836-b237-b72810c70c88', 'C', '0b7a56a9-5c40-4a30-9a79-924d8581366c', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.707494', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.707494');
INSERT INTO public.fee_his VALUES ('5d34f118-9fc4-4ccf-a320-954847110c80', 'C', '8e3811af-c41d-4b43-93c5-ed1bdce8be3f', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.773533', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.773533');
INSERT INTO public.fee_his VALUES ('7134b85a-2d65-4f00-94c9-62b0fd90c450', 'C', '49dc0cee-becf-40e6-a8b5-2bb305cf019e', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.821849', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.821849');
INSERT INTO public.fee_his VALUES ('c0e86618-deec-442d-96d9-c6131a563eb8', 'C', '337c9555-8ab0-4ba8-8461-5befcf8ee9b6', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.847213', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.847213');
INSERT INTO public.fee_his VALUES ('11bf2a46-22b3-475f-8ae9-11b4dd20badb', 'C', '1ee2214d-f301-402c-a34e-cddf2e7bf770', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.875296', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:58:26.875296');
INSERT INTO public.fee_his VALUES ('d5e5cc7c-63b4-41e4-bfbc-240b51f09532', 'C', 'f9de826e-a823-4769-b09d-c39e4254386c', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.867134', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.867134');
INSERT INTO public.fee_his VALUES ('59cd0b96-29fb-4120-b956-8145d3d2257b', 'C', '858fe6f7-2e7c-41e3-82de-b1d03d3a6be6', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.902619', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.902619');
INSERT INTO public.fee_his VALUES ('d0076ce7-7b5c-4113-8829-b2ba808a2f51', 'C', 'ab04c54b-04e7-4851-9ff4-bbd6186cfd5d', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.939709', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.939709');
INSERT INTO public.fee_his VALUES ('7e4db92a-9370-4483-a400-3cc27b0c4311', 'C', '831e7a6d-a15b-4f87-b354-06bb6362065d', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.964011', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.964011');
INSERT INTO public.fee_his VALUES ('d0e6fddd-0b2b-450e-99e1-49005d8394b4', 'C', '69b5e004-b9dc-4182-b8e0-d2645b06dede', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.983199', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:08:20.983199');
INSERT INTO public.fee_his VALUES ('924f604f-37b6-40be-8efb-ee0e422ea942', 'C', 'b41e0e50-1039-4e9a-840b-58bbb0fe4f59', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:02.912174', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:02.912174');
INSERT INTO public.fee_his VALUES ('2115f1e6-43a7-48ee-b31e-78cc203c3020', 'C', 'f57ca2a7-01e6-43d5-ada6-22004a2e536f', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:02.954925', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:02.954925');
INSERT INTO public.fee_his VALUES ('a797c94a-c2b4-41f1-9704-e7641c0074ed', 'C', '6e32ae76-08a3-4d63-bbf0-58ff24ce5b6d', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:02.980018', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:02.980018');
INSERT INTO public.fee_his VALUES ('0637cd76-3013-490c-b4ab-ce889d7b03af', 'C', '7107d200-9769-4b71-b14a-aa79277266c9', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:03.007676', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:03.007676');
INSERT INTO public.fee_his VALUES ('059c0c1e-5386-4356-a101-56ad61d33464', 'C', '84c77d94-40d7-4813-b953-16c8c9bc4f49', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:03.030004', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:14:03.030004');
INSERT INTO public.fee_his VALUES ('24628e19-46a2-4055-b1d6-963e56c98b4f', 'C', 'f81a2618-4f4a-486a-b89c-a5e36c5ef7dd', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.229619', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.229619');
INSERT INTO public.fee_his VALUES ('c893b81a-1cc0-409f-b8d7-bd4021d7631e', 'C', 'c1a19631-c988-4418-b3ac-dffda0002ca8', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.277633', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.277633');
INSERT INTO public.fee_his VALUES ('40a85225-ef3b-45f3-8d65-2854debdcef9', 'C', '8f230d9f-e165-4bc1-be63-836f2f5873c8', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.297849', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.297849');
INSERT INTO public.fee_his VALUES ('04342232-51eb-4154-933d-5b531563fa4f', 'C', '117e78fa-74bc-44a7-8b73-59a8b83d0fd9', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.316497', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.316497');
INSERT INTO public.fee_his VALUES ('ad785491-8d20-45a7-a930-99cfa5271b03', 'C', '9d1c78c3-8061-4066-bef0-714d6818e459', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.335378', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:15:56.335378');
INSERT INTO public.fee_his VALUES ('93b1917c-0d20-4547-a713-3d83623796ec', 'C', 'e4691bd1-86f7-42ec-afd3-5fb6d5681cd6', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '20251231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.331195', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.331195');
INSERT INTO public.fee_his VALUES ('ca935883-09e2-4947-bb20-436d088174ab', 'C', '9099c04d-9c8f-404a-b179-e36af5b013d4', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20260101', '20260131', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.367523', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.367523');
INSERT INTO public.fee_his VALUES ('5e6453ac-cab0-49db-b3dc-3c163b2771c0', 'C', 'cb22a84f-a71e-4a7d-8c44-e2b5af4e3539', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20260201', '20260228', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.400222', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.400222');
INSERT INTO public.fee_his VALUES ('3b19313e-3891-44db-9cb0-be123be4d8da', 'C', 'a182738d-1924-419a-b9c0-374d41dc542d', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20260301', '20260331', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.434608', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.434608');
INSERT INTO public.fee_his VALUES ('f4df0edf-02d1-43ed-84e2-7da3695d0cec', 'C', '930d56db-490c-4b90-8ac3-c76207eec84c', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20260401', '20260430', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.46237', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.46237');
INSERT INTO public.fee_his VALUES ('4336133c-c26c-43be-bd82-31bb454e8b96', 'C', '97a31686-f719-4e72-83e0-604b81db2f3d', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251020', '20251130', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:36:52.386394', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:36:52.386394');
INSERT INTO public.fee_his VALUES ('875589e3-de88-4584-b42b-4a38222ba899', 'U', '97a31686-f719-4e72-83e0-604b81db2f3d', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '004', '010', 88, 566.220000, '20251020', '20251230', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:36:52.386394', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:44:01.439838');
INSERT INTO public.fee_his VALUES ('1e535faf-0f8f-40d9-bedf-10a741144890', 'C', '90ef7699-4121-415a-a402-bada2f13d1f0', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20251022', '20251031', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:04:21.822224', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:04:21.822224');
INSERT INTO public.fee_his VALUES ('8876ad70-b9ea-4261-84b6-3a0502994c51', 'C', 'a7426c04-89e3-4782-918c-aab9ec91f621', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20251101', '20251127', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:33:29.353863', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:33:29.353863');
INSERT INTO public.fee_his VALUES ('323b1707-0dcf-49ee-b973-dc8b408673d3', 'C', '70b502fd-13a3-499d-9e1a-c579d0967e08', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20251128', '20260121', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.127577', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.127577');
INSERT INTO public.fee_his VALUES ('0596f964-6d61-4968-9474-8d3c37e88784', 'C', '8c0f6c96-30c6-4d1c-90fc-2c6bd5d68bf0', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20260122', '20260228', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.151486', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.151486');
INSERT INTO public.fee_his VALUES ('353203ae-1c20-451b-b94b-4476cf7ec015', 'C', '8173bf93-767f-4e53-a4c1-c89a0b1e3b07', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20260301', '20260831', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.172433', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.172433');
INSERT INTO public.fee_his VALUES ('b88b52c5-9ef6-432f-a639-ac423bdfca32', 'U', '8173bf93-767f-4e53-a4c1-c89a0b1e3b07', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 500, 0.000000, '20260301', '20260831', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.172433', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:35:10.672023');
INSERT INTO public.fee_his VALUES ('450ce262-db7a-4d34-a480-7ec10fe51a3b', 'U', '8c0f6c96-30c6-4d1c-90fc-2c6bd5d68bf0', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 22, 0.000000, '20260122', '20260228', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.151486', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:35:20.823223');
INSERT INTO public.fee_his VALUES ('01185757-9ba5-4a72-b066-0d5935cb5811', 'U', '70b502fd-13a3-499d-9e1a-c579d0967e08', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 33, 0.000000, '20251128', '20260121', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.127577', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:35:20.864688');
INSERT INTO public.fee_his VALUES ('18794471-e702-4511-86a8-865ce04b7296', 'U', 'a7426c04-89e3-4782-918c-aab9ec91f621', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 11, 0.000000, '20251101', '20251127', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:33:29.353863', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:35:20.894401');
INSERT INTO public.fee_his VALUES ('b87d7239-331f-421d-9b36-f17e709a1faa', 'U', '8173bf93-767f-4e53-a4c1-c89a0b1e3b07', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 500, 0.000000, '20260301', '20260831', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.172433', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:36:37.521749');
INSERT INTO public.fee_his VALUES ('3f9951d7-1719-4356-889d-33e25c774806', 'U', '8c0f6c96-30c6-4d1c-90fc-2c6bd5d68bf0', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 22, 0.000000, '20260122', '20260228', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.151486', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:36:37.546146');
INSERT INTO public.fee_his VALUES ('7194c9c1-5866-4cfe-8948-30ad0358673e', 'U', '8c0f6c96-30c6-4d1c-90fc-2c6bd5d68bf0', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 22, 0.000000, '20260122', '20260228', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.151486', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:36:44.0745');
INSERT INTO public.fee_his VALUES ('00db48a5-f4fb-4008-a8af-e763cb6d09c1', 'U', '8173bf93-767f-4e53-a4c1-c89a0b1e3b07', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '040', 500, 300.000000, '20260301', '20260831', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.172433', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:39:03.989356');
INSERT INTO public.fee_his VALUES ('e032de25-d2cf-40d0-bd8a-ea7247cdb611', 'U', '8173bf93-767f-4e53-a4c1-c89a0b1e3b07', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '040', 500, 3.220000, '20260301', '20260831', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.172433', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:39:13.00318');
INSERT INTO public.fee_his VALUES ('be80e7ac-1c4c-4edb-8b66-b37e2b19209e', 'C', '8cf0f849-17a8-4524-804d-3143f2934bdc', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '020', '010', 0, 0.000000, '20251001', '20251030', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.744769', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.744769');
INSERT INTO public.fee_his VALUES ('34aa4dbe-dc0b-4107-99dd-3be2f29b532a', 'C', '179dc346-e238-4876-9293-2a69f45de609', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '020', '010', 0, 0.000000, '20251031', '20251118', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.797796', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.797796');
INSERT INTO public.fee_his VALUES ('e8e35ac1-a26b-4363-b7fe-6ff3feddab34', 'C', '799b8a29-bfbb-4996-9bd2-bc8fe71cf92d', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '020', '010', 0, 0.000000, '20251119', '20251231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.819935', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.819935');
INSERT INTO public.fee_his VALUES ('193a8314-e22b-46cd-b6bd-87cc6191d54c', 'C', 'd97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20251024', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385');
INSERT INTO public.fee_his VALUES ('aa963415-7af6-4865-8892-524243d7bd9e', 'U', '6c46cf8d-68b4-4963-8fc4-881bd66d262b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, 0.000000, '20250101', '20251023', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:01:55.461444', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.412051');
INSERT INTO public.fee_his VALUES ('0e6c8703-3553-4eec-834b-17e7824df29a', 'U', 'd97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 20, 0.000000, '20251024', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:13:43.475107');
INSERT INTO public.fee_his VALUES ('8a183cbc-a70a-4b74-b801-ec18632a208b', 'U', '8c0f6c96-30c6-4d1c-90fc-2c6bd5d68bf0', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '040', 55, 4.000000, '20260122', '20260228', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.151486', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:13:50.451282');
INSERT INTO public.fee_his VALUES ('998e69f8-8855-48f0-b57c-7ccefdb678cc', 'U', 'd97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 20, 0.000000, '20251024', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:14:16.053069');
INSERT INTO public.fee_his VALUES ('989b0ae0-ec83-4496-be41-6be9e9c075b1', 'U', 'd97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 21, 0.000000, '20251024', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:14:25.57635');
INSERT INTO public.fee_his VALUES ('dd15462c-8268-4105-b151-5757fc97ebc1', 'U', 'd97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 21, 0.000000, '20251024', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:14:39.436066');
INSERT INTO public.fee_his VALUES ('08634a56-db30-471d-916a-22b7a0a11121', 'U', 'd97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 21000, 0.000000, '20251024', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:14:49.72998');
INSERT INTO public.fee_his VALUES ('d7c161f6-b18f-4d5e-a31f-b525cbeba134', 'U', 'd97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1001, 0.000000, '20251024', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:15:20.297586');
INSERT INTO public.fee_his VALUES ('3a7a47b9-1fe8-4574-8faa-b50d2abd7ca9', 'D', 'd97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1001, 0.000000, '20251024', '99991231', NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:51:56.37649');
INSERT INTO public.fee_his VALUES ('f14a172b-1fcc-4160-982b-57fea5262d7b', 'U', '6c46cf8d-68b4-4963-8fc4-881bd66d262b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, 0.000000, '20250101', '20251029', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:01:55.461444', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:53:44.577603');
INSERT INTO public.fee_his VALUES ('8fce0185-1b92-4ce5-8cef-f9144160396e', 'C', '19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '040', 0, 0.000000, '20251030', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446');
INSERT INTO public.fee_his VALUES ('8d0c9e36-858d-4f03-b3ae-22cd65188374', 'U', '19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '040', 0, 0.000000, '20251030', '20251201', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:01:55.267295');
INSERT INTO public.fee_his VALUES ('b9541399-d84c-4de7-8e3c-10f0b09d167d', 'U', '6c46cf8d-68b4-4963-8fc4-881bd66d262b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, 0.000000, '20250101', '20251029', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:01:55.461444', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:01:55.30286');
INSERT INTO public.fee_his VALUES ('e671173e-413b-4cd4-bd5d-c373bb3f3ce9', 'U', '19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '040', 0, 0.000000, '20251030', '20251201', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:02:02.075228');
INSERT INTO public.fee_his VALUES ('cbac9574-9b68-4bbb-b391-06a02f691253', 'U', '179dc346-e238-4876-9293-2a69f45de609', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '020', '010', 0, 0.000000, '20251031', '20251118', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.797796', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:03:05.91281');
INSERT INTO public.fee_his VALUES ('0c958769-34b1-4663-9331-9e440dea1f2e', 'U', '8cf0f849-17a8-4524-804d-3143f2934bdc', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '020', '010', 0, 0.000000, '20251001', '20251030', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.744769', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:03:05.94231');
INSERT INTO public.fee_his VALUES ('a6f18fa7-8dc9-4319-b113-d33cea453134', 'U', '19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 3.000000, '20251030', '20251201', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:11:21.211291');
INSERT INTO public.fee_his VALUES ('86b6f387-df30-4ade-83a6-80b6508fa8ac', 'U', '19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 4.000000, '20251030', '20251201', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:15:00.649001');
INSERT INTO public.fee_his VALUES ('5a0c4a91-1168-4184-ad3f-f9fc802d2bdb', 'C', '54bed6ef-731b-4ca6-8cb4-80fcbb0f7df2', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20270101', '20271231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.142128', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.142128');
INSERT INTO public.fee_his VALUES ('402d83c6-cdcb-4344-81df-571233a1795c', 'C', '8ea3ea3a-ef71-4c5c-8eca-e0e1f651482c', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20260101', '20261231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.175659', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.175659');
INSERT INTO public.fee_his VALUES ('8703249f-8be0-4d36-854e-41318400b032', 'C', '1cbe1e39-caf2-4000-a602-c140090a4b9c', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20251202', '20251231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.195552', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.195552');
INSERT INTO public.fee_his VALUES ('b9d3f190-dc23-4ee6-9391-3d728d395c03', 'U', '19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 4.000000, '20251030', '20251201', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.221408');
INSERT INTO public.fee_his VALUES ('5edf4222-37c6-4159-8d32-b36044744996', 'U', '6c46cf8d-68b4-4963-8fc4-881bd66d262b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 22, 0.000000, '20250101', '20251029', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:01:55.461444', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.237067');
INSERT INTO public.fee_his VALUES ('a279cc2c-8937-4d6e-ac2a-66ffe0ef716c', 'U', '54bed6ef-731b-4ca6-8cb4-80fcbb0f7df2', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20270101', '20271231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.142128', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:53.186732');
INSERT INTO public.fee_his VALUES ('ce78a573-27b3-415c-9743-3e7ecb8346de', 'U', '8ea3ea3a-ef71-4c5c-8eca-e0e1f651482c', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20260101', '20261231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.175659', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:53.212207');
INSERT INTO public.fee_his VALUES ('1117285e-d229-412d-81d7-d03caeee864f', 'U', '1cbe1e39-caf2-4000-a602-c140090a4b9c', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 0.000000, '20251202', '20251231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.195552', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:53.23375');
INSERT INTO public.fee_his VALUES ('2f14985e-b6c4-4826-bd3b-ed7a44e75565', 'U', '19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 4.000000, '20251030', '20251201', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:53.269798');
INSERT INTO public.fee_his VALUES ('902668cb-f161-4000-9340-c4d62546f02d', 'U', '6c46cf8d-68b4-4963-8fc4-881bd66d262b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 22, 0.000000, '20250101', '20251029', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:01:55.461444', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:53.286862');
INSERT INTO public.fee_his VALUES ('e8c17d01-32d7-4d39-b108-0dd4c658c58c', 'U', '8ea3ea3a-ef71-4c5c-8eca-e0e1f651482c', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20251202', '20261231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.175659', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:23:57.482558');
INSERT INTO public.fee_his VALUES ('d99857a4-87c2-4d6d-a3f9-fb1859da593c', 'D', '1cbe1e39-caf2-4000-a602-c140090a4b9c', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 0.000000, '20251202', '20251231', NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.195552', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:23:57.523228');
INSERT INTO public.fee_his VALUES ('32bb4c36-6d7f-4777-ad04-62eeb2231035', 'U', '54bed6ef-731b-4ca6-8cb4-80fcbb0f7df2', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20270101', '20280229', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.142128', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:32:28.376403');
INSERT INTO public.fee_his VALUES ('6312c950-7a22-4e86-8e37-fabef46b967f', 'C', '92a1c47c-d02a-48f8-b81b-abfd4e624827', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280902', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.006351', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.006351');
INSERT INTO public.fee_his VALUES ('7b3a07ae-70f8-4810-a1d8-e2ea655d5b5e', 'C', 'ccd44d73-b374-45dd-9e68-3883b7cee494', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280802', '20280901', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.037098', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.037098');
INSERT INTO public.fee_his VALUES ('3b413ac6-22ba-4f7e-9422-d54221151e86', 'C', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955');
INSERT INTO public.fee_his VALUES ('09873feb-a328-44ca-b6c9-97e8c2370cdf', 'C', '5c9e20eb-7ce9-48d7-8b29-1944cccd5178', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280602', '20280701', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.086754', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.086754');
INSERT INTO public.fee_his VALUES ('28e95f59-1d66-46bb-8da8-bde70260f2ae', 'C', 'bc1eb67c-70ea-436d-9251-8066d36a682a', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280502', '20280601', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701');
INSERT INTO public.fee_his VALUES ('070c4882-6654-430b-bfda-be051ed64dde', 'C', 'e98c1a84-463e-4b79-bd54-cb8a72f42f11', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280402', '20280501', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.129329', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.129329');
INSERT INTO public.fee_his VALUES ('c7a6521d-94de-4b4b-a8e4-62627d56fe46', 'C', '5631b757-b3d9-48bf-bac1-3a1351cc83e7', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280301', '20280401', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.150418', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.150418');
INSERT INTO public.fee_his VALUES ('aac29ea2-4789-411c-9bd4-0ec39d4d8b0d', 'U', '92a1c47c-d02a-48f8-b81b-abfd4e624827', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280802', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.006351', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:56:45.408891');
INSERT INTO public.fee_his VALUES ('20fc4788-3bb0-4cb9-9bcc-d00e2dd6e2db', 'D', 'ccd44d73-b374-45dd-9e68-3883b7cee494', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280802', '20280901', NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.037098', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:56:45.425526');
INSERT INTO public.fee_his VALUES ('07568f1d-a24c-4b5f-9480-41b52750b702', 'D', '92a1c47c-d02a-48f8-b81b-abfd4e624827', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280802', '99991231', NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.006351', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:42:54.323922');
INSERT INTO public.fee_his VALUES ('f69b50f9-ae5e-4702-affe-3dfa3596122e', 'U', 'bc1eb67c-70ea-436d-9251-8066d36a682a', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 1000.000000, '20280502', '20280601', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 14:56:32.339208');
INSERT INTO public.fee_his VALUES ('5f3c2e34-45f7-4e4e-a438-6211c1f27a94', 'U', '19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 4.500000, '20251030', '20251201', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:03:06.192086');
INSERT INTO public.fee_his VALUES ('15493b69-8ce8-4891-ab65-302c56f2959d', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 5.235000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:04:19.685576');
INSERT INTO public.fee_his VALUES ('1d9967a9-d6ac-4c81-8967-c3204b8ea9ab', 'U', '5631b757-b3d9-48bf-bac1-3a1351cc83e7', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 2.500000, '20280301', '20280401', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.150418', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:04:47.311779');
INSERT INTO public.fee_his VALUES ('0769f643-64f8-4466-ae0b-293b5a43f449', 'U', '5631b757-b3d9-48bf-bac1-3a1351cc83e7', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 2.525000, '20280301', '20280401', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.150418', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:04:56.39943');
INSERT INTO public.fee_his VALUES ('1dd68068-3266-4c08-8bb2-d107d7edcca1', 'U', 'e98c1a84-463e-4b79-bd54-cb8a72f42f11', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 2500.000000, '20280402', '20280501', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.129329', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:05:05.41976');
INSERT INTO public.fee_his VALUES ('64b54b98-78f1-405e-8b97-b970b9b91bfa', 'U', '5631b757-b3d9-48bf-bac1-3a1351cc83e7', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 2.520000, '20280301', '20280401', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.150418', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:05:05.441758');
INSERT INTO public.fee_his VALUES ('432abf67-4f0c-42c3-894e-8d54a7dd2f80', 'U', 'bc1eb67c-70ea-436d-9251-8066d36a682a', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 1020.000000, '20280502', '20280601', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:08:00.370922');
INSERT INTO public.fee_his VALUES ('ff6d5250-bc7f-4f8e-8645-57c890c572a3', 'U', 'bc1eb67c-70ea-436d-9251-8066d36a682a', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 1050.000000, '20280502', '20280601', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:23:10.484661');
INSERT INTO public.fee_his VALUES ('a4b4a920-935b-436b-bec5-143ac3acb010', 'U', '5c9e20eb-7ce9-48d7-8b29-1944cccd5178', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1000, 0.000000, '20280602', '20280701', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.086754', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:23:16.717903');
INSERT INTO public.fee_his VALUES ('7daf5bbc-45f2-4b36-b1c6-4fbc64e9add8', 'U', 'bc1eb67c-70ea-436d-9251-8066d36a682a', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 1234.900000, '20280502', '20280601', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:26:40.304364');
INSERT INTO public.fee_his VALUES ('ddc86c56-58aa-4a85-8cff-2126c90c92ad', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '040', 2000, 5.235000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:32:27.861052');
INSERT INTO public.fee_his VALUES ('a463d745-54e7-4eb1-a973-255ca65e098a', 'U', '5631b757-b3d9-48bf-bac1-3a1351cc83e7', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 3.000000, '20280301', '20280401', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.150418', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:34:36.823976');
INSERT INTO public.fee_his VALUES ('8af1529a-219b-4655-bccc-430c1116a3a6', 'U', '54bed6ef-731b-4ca6-8cb4-80fcbb0f7df2', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, 0.000000, '20270101', '20280229', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.142128', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:34:47.671759');
INSERT INTO public.fee_his VALUES ('09335de6-45ad-435a-bb1b-1bc2bfe2b8fd', 'U', '5c9e20eb-7ce9-48d7-8b29-1944cccd5178', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, 0.000000, '20280602', '20280701', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.086754', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:45:08.890861');
INSERT INTO public.fee_his VALUES ('05aeadb2-5392-4848-adbf-0d0dbe9cacc4', 'U', '5c9e20eb-7ce9-48d7-8b29-1944cccd5178', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, 0.000000, '20280602', '20280701', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.086754', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:50:37.029755');
INSERT INTO public.fee_his VALUES ('156ba35b-4bc6-4b53-a44e-996f4c976ee3', 'U', '5c9e20eb-7ce9-48d7-8b29-1944cccd5178', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, 0.000000, '20280602', '20280701', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.086754', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:50:45.621637');
INSERT INTO public.fee_his VALUES ('1171fa7d-b774-4cbf-b9b0-fd1f0ebdb77a', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '040', 213, 5.235000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:53:18.376181');
INSERT INTO public.fee_his VALUES ('66093625-79b9-4277-9392-1ccbb1ff6bcf', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '040', 213, 5.235000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:01:00.812722');
INSERT INTO public.fee_his VALUES ('32df689c-6ce6-4aa0-980c-67b6b30b17f6', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '040', 213, 5.235000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:01:09.968214');
INSERT INTO public.fee_his VALUES ('749fe933-ea23-4bf4-afcc-dead41bab5ab', 'U', '5c9e20eb-7ce9-48d7-8b29-1944cccd5178', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280602', '20280701', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.086754', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:05:10.687883');
INSERT INTO public.fee_his VALUES ('a8904b7e-28ce-425f-83fa-6d19cfe8028b', 'U', '5631b757-b3d9-48bf-bac1-3a1351cc83e7', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 5.500000, '20280301', '20280401', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.150418', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:07:36.207002');
INSERT INTO public.fee_his VALUES ('61d2c15a-be61-4c7b-9502-e31a6ac06056', 'U', 'bc1eb67c-70ea-436d-9251-8066d36a682a', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 1234.000000, '20280502', '20280601', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:18:50.595683');
INSERT INTO public.fee_his VALUES ('4a58894b-590a-4e16-9c8d-061105ae475f', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 0.000000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:21:13.082046');
INSERT INTO public.fee_his VALUES ('1884e125-3a43-4c44-8180-4f49058d11e7', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 5.200000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:24:00.389613');
INSERT INTO public.fee_his VALUES ('5a6e837e-3152-47bb-a91a-2ec3736bc935', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 525.350000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:24:10.589792');
INSERT INTO public.fee_his VALUES ('2156feac-6a21-49d4-b4d1-7421b2b8b1c0', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 525.000000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:24:19.326045');
INSERT INTO public.fee_his VALUES ('c98dafed-e5a9-4e8d-8fd1-ae1e5a7c0600', 'U', 'bc1eb67c-70ea-436d-9251-8066d36a682a', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 6.300000, '20280502', '20280601', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:43:39.975188');
INSERT INTO public.fee_his VALUES ('6542bcac-1293-473b-b693-5fcae5935d61', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 525.500000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 17:43:20.204149');
INSERT INTO public.fee_his VALUES ('14803aae-67c8-45d3-baea-7d22aab10ff8', 'U', '85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 525.000000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 17:43:25.828743');


--
-- Data for Name: fee_mst; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.fee_mst VALUES ('06d0f75a-2517-4bc8-94aa-44159256e6d5', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '010', '010', '020', NULL, 1.000000, '20251023', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 09:10:17.669074', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 09:10:17.669074');
INSERT INTO public.fee_mst VALUES ('e0167de6-be10-43d9-a219-0b012b154a82', '5ae2a437-cd9e-4685-98a7-a1d783d16669', 33, '3333', '010', '020', '030', '040', 1000, 55.002300, '20251001', '20251119', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:18:31.859237', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:22:15.971733');
INSERT INTO public.fee_mst VALUES ('e0167de6-be10-43d9-a219-0b012b154a84', '5ae2a437-cd9e-4685-98a7-a1d783d16669', 33, '3333', '010', '020', '030', '009', 88, 566.220000, '20251120', '20251219', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:18:31.859', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:25:51.010412');
INSERT INTO public.fee_mst VALUES ('e0167de6-be10-43d9-a219-0b012b154a83', '5ae2a437-cd9e-4685-98a7-a1d783d16669', 33, '3333', '010', '020', '030', '040', 1000, 55.002300, '20251220', '99991231', '', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 14:18:31.859', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:25:51.045597');
INSERT INTO public.fee_mst VALUES ('699eb695-830c-4efa-b292-5f5862742f50', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251023', '20251023', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:08:06.243334', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:31.038931');
INSERT INTO public.fee_mst VALUES ('f385dd45-730c-4556-a567-ce493f0214d8', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251024', '20251119', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:31.076734', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:19:14.850296');
INSERT INTO public.fee_mst VALUES ('74cb887c-7e62-4e71-837b-6b9bc207129b', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251230', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:18:57.674713', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:21:19.849157');
INSERT INTO public.fee_mst VALUES ('02f653bd-1b47-4554-86b4-44b8facf7aef', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251120', '20251130', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:19:14.879117', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:50:55.785516');
INSERT INTO public.fee_mst VALUES ('aff592d3-a9f4-4aae-a9e5-addac4cb5564', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '030', '020', '020', NULL, 10.000000, '20251022', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 08:49:31.088284', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 08:49:31.088284');
INSERT INTO public.fee_mst VALUES ('343f50a0-8cbd-4a00-a953-16c2e615140e', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '111', '222', '333', '010', 88, 566.220000, '20251201', '20251229', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:50:55.809311', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:50:55.809311');
INSERT INTO public.fee_mst VALUES ('d97057be-0324-4300-adeb-5722836f8d5b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1001, 0.000000, '20251024', '99991231', NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:08:14.376385', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:51:56.37649');
INSERT INTO public.fee_mst VALUES ('9ae7e2d2-ed60-4332-a865-7867b06871cf', '5ae2a437-cd9e-4685-98a7-a1d783d16669', NULL, NULL, '010', '020', '010', '010', 88, 566.220000, '20251022', '99991231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 17:27:06.028554', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-21 17:21:37.928443');
INSERT INTO public.fee_mst VALUES ('e4691bd1-86f7-42ec-afd3-5fb6d5681cd6', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20251201', '20251231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.331195', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.331195');
INSERT INTO public.fee_mst VALUES ('9099c04d-9c8f-404a-b179-e36af5b013d4', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20260101', '20260131', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.367523', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.367523');
INSERT INTO public.fee_mst VALUES ('cb22a84f-a71e-4a7d-8c44-e2b5af4e3539', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20260201', '20260228', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.400222', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.400222');
INSERT INTO public.fee_mst VALUES ('a182738d-1924-419a-b9c0-374d41dc542d', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20260301', '20260331', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.434608', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.434608');
INSERT INTO public.fee_mst VALUES ('930d56db-490c-4b90-8ac3-c76207eec84c', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '003', '010', 88, 566.220000, '20260401', '20260430', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.46237', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:22:22.46237');
INSERT INTO public.fee_mst VALUES ('97a31686-f719-4e72-83e0-604b81db2f3d', '503a65f4-73b9-476e-9831-23a8982dd62b', NULL, NULL, '001', '002', '004', '010', 88, 566.220000, '20251020', '20251230', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:36:52.386394', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 09:44:01.439838');
INSERT INTO public.fee_mst VALUES ('90ef7699-4121-415a-a402-bada2f13d1f0', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20251022', '20251031', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:04:21.822224', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:04:21.822224');
INSERT INTO public.fee_mst VALUES ('90ef7699-4121-415a-a402-bada2f13d1fz', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20250801', '20251021', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:04:21.822224', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:04:21.822224');
INSERT INTO public.fee_mst VALUES ('70b502fd-13a3-499d-9e1a-c579d0967e08', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 33, 0.000000, '20251128', '20260121', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.127577', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:35:20.864688');
INSERT INTO public.fee_mst VALUES ('a7426c04-89e3-4782-918c-aab9ec91f621', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '010', 11, 0.000000, '20251101', '20251127', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:33:29.353863', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:35:20.894401');
INSERT INTO public.fee_mst VALUES ('799b8a29-bfbb-4996-9bd2-bc8fe71cf92d', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '020', '010', 0, 0.000000, '20251119', '20251231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.819935', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.819935');
INSERT INTO public.fee_mst VALUES ('8ea3ea3a-ef71-4c5c-8eca-e0e1f651482c', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20251202', '20261231', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.175659', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:23:57.482558');
INSERT INTO public.fee_mst VALUES ('8173bf93-767f-4e53-a4c1-c89a0b1e3b07', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '040', 500, 3.220000, '20260301', '20260831', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.172433', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:39:13.00318');
INSERT INTO public.fee_mst VALUES ('8c0f6c96-30c6-4d1c-90fc-2c6bd5d68bf0', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '010', '040', 55, 4.000000, '20260122', '20260228', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:34:13.151486', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:13:50.451282');
INSERT INTO public.fee_mst VALUES ('179dc346-e238-4876-9293-2a69f45de609', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '020', '010', 0, 0.000000, '20251031', '20251118', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.797796', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:03:05.91281');
INSERT INTO public.fee_mst VALUES ('54bed6ef-731b-4ca6-8cb4-80fcbb0f7df2', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 1200, 0.000000, '20270101', '20280229', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.142128', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:34:47.671759');
INSERT INTO public.fee_mst VALUES ('8cf0f849-17a8-4524-804d-3143f2934bdc', 'd3b068ee-2ccc-4178-a6c3-982ae50ae1bd', NULL, NULL, '010', '010', '020', '010', 0, 0.000000, '20251001', '20251030', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:45:15.744769', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:03:05.94231');
INSERT INTO public.fee_mst VALUES ('6c46cf8d-68b4-4963-8fc4-881bd66d262b', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 22, 0.000000, '20250101', '20251029', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 10:01:55.461444', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:53.286862');
INSERT INTO public.fee_mst VALUES ('1cbe1e39-caf2-4000-a602-c140090a4b9c', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 0.000000, '20251202', '20251231', NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:19:16.195552', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:23:57.523228');
INSERT INTO public.fee_mst VALUES ('ccd44d73-b374-45dd-9e68-3883b7cee494', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280802', '20280901', NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.037098', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:56:45.425526');
INSERT INTO public.fee_mst VALUES ('92a1c47c-d02a-48f8-b81b-abfd4e624827', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280802', '99991231', NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.006351', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 17:42:54.323922');
INSERT INTO public.fee_mst VALUES ('19407c76-c7d0-48dd-89b3-a1f7a6e2b68d', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 4.500000, '20251030', '20251201', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:56:20.75446', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:03:06.192086');
INSERT INTO public.fee_mst VALUES ('5c9e20eb-7ce9-48d7-8b29-1944cccd5178', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '010', 0, 0.000000, '20280602', '20280701', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.086754', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:05:10.687883');
INSERT INTO public.fee_mst VALUES ('5631b757-b3d9-48bf-bac1-3a1351cc83e7', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 5.500000, '20280301', '20280401', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.150418', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:07:36.207002');
INSERT INTO public.fee_mst VALUES ('e98c1a84-463e-4b79-bd54-cb8a72f42f11', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 2500.000000, '20280402', '20280501', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.129329', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 15:05:05.41976');
INSERT INTO public.fee_mst VALUES ('bc1eb67c-70ea-436d-9251-8066d36a682a', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '020', 0, 6.300000, '20280502', '20280601', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.10701', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 16:43:39.975188');
INSERT INTO public.fee_mst VALUES ('85c9abb0-f59e-4017-88b1-ebb621e09e87', '678022f3-3add-433e-a7d8-b7f2ac510082', NULL, NULL, '010', '010', '010', '030', 0, 525.000000, '20280702', '20280801', NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:55:29.059955', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 17:43:25.828743');


--
-- Data for Name: file_mst; Type: TABLE DATA; Schema: public; Owner: daon
--



--
-- Data for Name: locale_message_mst; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.locale_message_mst VALUES ('36c78643-45a2-4364-bc5a-90743be36341', '0000', '정상 처리 되었습니다.', 'Normal processed.', 'insert', '2025-07-15 11:27:34.298', 'insert', '2025-07-15 11:27:34.298');
INSERT INTO public.locale_message_mst VALUES ('08ac4e10-a4c2-4156-bab0-006a02e4a942', 'E9999', '시스템 오류가 발생하였습니다.', 'System errors have occurred.', 'insert', '2025-07-15 11:28:13.316', 'insert', '2025-07-15 11:28:13.316');
INSERT INTO public.locale_message_mst VALUES ('87ad1357-7226-429e-8dc7-d0a37c18710f', 'E9998', 'Message Code 정보가 없습니다.', 'There is no Message Code information.', 'insert', '2025-07-22 11:35:52.595', 'insert', '2025-07-22 11:35:52.595');
INSERT INTO public.locale_message_mst VALUES ('641ab4d9-b5f0-4492-a704-44e33a01a17c', 'E9101', '등록되지 않은 사용자 입니다.', 'Unregistered user.', 'insert', '2025-07-31 10:08:17.277', 'insert', '2025-07-31 10:08:17.277');
INSERT INTO public.locale_message_mst VALUES ('150f0ded-60bb-478c-a32e-646b6b50345a', 'E9103', '자격 증명에 실패하였습니다.', 'Failed to be credited.', 'insert', '2025-07-31 10:27:37.767', 'insert', '2025-07-31 10:27:37.767');
INSERT INTO public.locale_message_mst VALUES ('31340fa2-410e-4907-8a27-1e644c032006', 'E9102', '로그인 정보가 잘못되었습니다.', 'Login information is wrong.', 'insert', '2025-07-31 14:29:21.892', 'insert', '2025-07-31 14:29:21.892');
INSERT INTO public.locale_message_mst VALUES ('38bf253c-a3c9-4e80-9fd3-9ca6ee1ff1d1', 'E9151', '관리자 권한 설정 정보가 없습니다.', 'There is no administrator setting information.', 'insert', '2025-08-04 14:07:33.088', 'insert', '2025-08-04 14:07:33.088');
INSERT INTO public.locale_message_mst VALUES ('896425e0-91d8-4831-8e67-25935a5df550', 'E9104', '중복된 값이 존재합니다.', 'There is no administrator setting information.', 'insert', '2025-08-11 16:07:19.956', 'insert', '2025-08-11 16:07:19.956');
INSERT INTO public.locale_message_mst VALUES ('1f839021-9df8-4828-9936-e7fb77848c81', 'E9100', '{0} 값이 없습니다.', '{0} There is no value.', 'insert', '2025-07-15 11:28:41.912', 'insert', '2025-07-15 11:28:41.912');
INSERT INTO public.locale_message_mst VALUES ('e1fa17d7-293e-4f21-b111-191873d8ad74', 'E9105', '{0} 을(를) 확인해주세요.', 'Please check {0}.', 'insert', '2025-10-22 00:15:55.231633', 'insert', '2025-10-22 00:15:55.231633');
INSERT INTO public.locale_message_mst VALUES ('342e72fb-225f-466c-857a-cb1f640189db', 'E9106', '중복된 {0} 값이 존재합니다.', 'Duplicate {0} value exists.', 'insert', '2025-10-22 00:25:36.387512', 'insert', '2025-10-22 00:25:36.387512');
INSERT INTO public.locale_message_mst VALUES ('bba2efe6-1928-474b-a840-57705f4dd184', 'E9107', '필수값이 없습니다.', 'Required value is missing.', 'insert', '2025-10-22 00:45:09.001597', 'insert', '2025-10-22 00:45:09.001597');


--
-- Data for Name: login_log; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.login_log VALUES ('b137b9e4-1c17-4d48-80e0-f4a8cd711786', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 15:17:38.907664', 'admin', '2025-10-14 15:17:38.907664');
INSERT INTO public.login_log VALUES ('a9714a09-5432-48ea-b1d3-7412f0d7d756', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 15:41:33.380481', 'admin', '2025-10-14 15:41:33.380481');
INSERT INTO public.login_log VALUES ('64de745c-59d6-45fb-bd02-3ff2ee248252', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 15:46:18.16647', 'admin', '2025-10-14 15:46:18.16647');
INSERT INTO public.login_log VALUES ('2684af7f-c085-4cbc-8394-d0935b0bf72b', 'admin', '172.30.1.98', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 15:58:26.504639', 'admin', '2025-10-14 15:58:26.504639');
INSERT INTO public.login_log VALUES ('38fb74d2-a7a5-4201-b5bd-db8e872a52ef', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 15:59:19.802266', 'admin', '2025-10-14 15:59:19.802266');
INSERT INTO public.login_log VALUES ('dc106c94-1d32-4388-9294-b6012210407a', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 16:00:06.757016', 'admin', '2025-10-14 16:00:06.757016');
INSERT INTO public.login_log VALUES ('cafa064d-3f6b-4632-b37f-a33922e0c8e5', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 16:00:19.83553', 'admin', '2025-10-14 16:00:19.83553');
INSERT INTO public.login_log VALUES ('ba4a1951-77d6-4a1a-8267-43cc092d290d', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 16:04:16.903639', 'admin', '2025-10-14 16:04:16.903639');
INSERT INTO public.login_log VALUES ('9b91f45c-5a0b-4ced-931c-ec7f3d78b00a', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 16:16:43.68108', 'admin', '2025-10-14 16:16:43.68108');
INSERT INTO public.login_log VALUES ('5399a3bf-608a-429c-aad1-68b939197f29', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 16:31:32.625327', 'admin', '2025-10-14 16:31:32.625327');
INSERT INTO public.login_log VALUES ('5ededb26-cd6a-4071-88e5-aa3848bd0169', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 16:34:32.006992', 'admin', '2025-10-14 16:34:32.006992');
INSERT INTO public.login_log VALUES ('96f5a5f0-032f-4e78-a29c-6d354bd81879', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 16:35:09.779989', 'admin', '2025-10-14 16:35:09.779989');
INSERT INTO public.login_log VALUES ('961a1ff4-27a0-4b3f-8f8d-8ee7a5650e49', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 16:49:27.422971', 'admin', '2025-10-14 16:49:27.422971');
INSERT INTO public.login_log VALUES ('3da19bc3-b6d3-4f8e-b4eb-ccbb0b007547', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 17:13:14.391287', 'admin', '2025-10-14 17:13:14.391287');
INSERT INTO public.login_log VALUES ('c95e0ff5-3ce1-4c86-9171-d6cb75685d6c', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 17:13:24.06378', 'admin', '2025-10-14 17:13:24.06378');
INSERT INTO public.login_log VALUES ('7670d2f9-7cc4-440c-b8f6-52379e9e9c5c', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 17:23:28.79142', 'admin', '2025-10-14 17:23:28.79142');
INSERT INTO public.login_log VALUES ('a275e23e-f85c-4ab4-8da0-7cf534d55863', 'admin', '172.30.1.98', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 17:31:19.354433', 'admin', '2025-10-14 17:31:19.354433');
INSERT INTO public.login_log VALUES ('119048f8-bb3e-4cbd-b087-e54bbbc0fdd9', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-14 17:45:59.405178', 'admin', '2025-10-14 17:45:59.405178');
INSERT INTO public.login_log VALUES ('d6d24cc1-0040-4b69-a63a-4f044c5a26a9', 'admin', '172.30.1.71', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 08:57:12.279433', 'admin', '2025-10-15 08:57:12.279433');
INSERT INTO public.login_log VALUES ('fdb61c6a-bc5e-4b1f-8d6b-6d49160225ac', 'admin', '172.30.1.71', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 08:58:34.608664', 'admin', '2025-10-15 08:58:34.608664');
INSERT INTO public.login_log VALUES ('7e620dda-e356-4736-b628-33aaa17bb07f', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 09:28:16.951593', 'admin', '2025-10-15 09:28:16.951593');
INSERT INTO public.login_log VALUES ('83d2919a-fe4c-4691-994e-77f6a246c78f', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 09:28:37.257634', 'admin', '2025-10-15 09:28:37.257634');
INSERT INTO public.login_log VALUES ('0f6c044b-cba7-45cd-8f1a-d82023d1c307', 'admin', '172.30.1.71', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 12:08:53.888823', 'admin', '2025-10-15 12:08:53.888823');
INSERT INTO public.login_log VALUES ('6f6a94f4-b192-4d9c-8492-2e15728b426b', 'admin', '172.30.1.71', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 13:42:03.085141', 'admin', '2025-10-15 13:42:03.085141');
INSERT INTO public.login_log VALUES ('b00897f0-94c3-4539-9444-32b3f6e6641b', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 13:55:08.491865', 'admin', '2025-10-15 13:55:08.491865');
INSERT INTO public.login_log VALUES ('f31b0890-51be-4bfd-90ae-9d8e6a0cb8f1', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 13:55:21.770213', 'admin', '2025-10-15 13:55:21.770213');
INSERT INTO public.login_log VALUES ('3f16d6e6-a6d4-442c-80ac-b4f2370af503', 'admin', '172.30.1.71', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 14:41:40.01411', 'admin', '2025-10-15 14:41:40.01411');
INSERT INTO public.login_log VALUES ('a96e0df3-fa31-4333-b367-0af837290a8f', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-15 16:04:22.289218', 'admin', '2025-10-15 16:04:22.289218');
INSERT INTO public.login_log VALUES ('8231c97b-7486-47d2-81af-b5d16d405f58', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-16 13:14:36.519861', 'admin', '2025-10-16 13:14:36.519861');
INSERT INTO public.login_log VALUES ('47f1029e-dffb-4685-9d35-cb0ec2515977', 'admin', '172.30.1.71', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-16 14:52:19.797982', 'admin', '2025-10-16 14:52:19.797982');
INSERT INTO public.login_log VALUES ('a2154d83-9e62-480c-814e-4c93bce5796a', 'admin', '172.30.1.98', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-16 18:32:48.613214', 'admin', '2025-10-16 18:32:48.613214');
INSERT INTO public.login_log VALUES ('f274be10-add3-4b6a-8a1a-0185e8cdf84b', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-17 14:03:32.898403', 'admin', '2025-10-17 14:03:32.898403');
INSERT INTO public.login_log VALUES ('25c25a44-0575-4457-981e-6ff09f05071b', 'admin', '172.30.1.71', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-17 14:53:06.846231', 'admin', '2025-10-17 14:53:06.846231');
INSERT INTO public.login_log VALUES ('86ac2f30-e734-4e3b-afb6-c106e2783be9', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-17 15:44:10.44647', 'admin', '2025-10-17 15:44:10.44647');
INSERT INTO public.login_log VALUES ('694d4828-2387-4f0a-9f8d-f90f7fee70e8', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-17 15:54:21.102628', 'admin', '2025-10-17 15:54:21.102628');
INSERT INTO public.login_log VALUES ('5a11a7bd-873a-4023-8e71-7d60dae0b949', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-17 15:58:25.608885', 'admin', '2025-10-17 15:58:25.608885');
INSERT INTO public.login_log VALUES ('9be356eb-9847-4dfa-9dd1-b53a61cf0f4a', 'admin', '172.30.1.71', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-20 08:53:54.719156', 'admin', '2025-10-20 08:53:54.719156');
INSERT INTO public.login_log VALUES ('ad5becc1-8981-41e8-83ea-5a7378d19435', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-20 09:23:04.964954', 'admin', '2025-10-20 09:23:04.964954');
INSERT INTO public.login_log VALUES ('7301dceb-08e5-4bb6-88ec-61fd43c1aa82', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-20 10:05:59.186207', 'admin', '2025-10-20 10:05:59.186207');
INSERT INTO public.login_log VALUES ('7239dea7-1541-4bde-9657-085103514433', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-20 10:50:27.480217', 'admin', '2025-10-20 10:50:27.480217');
INSERT INTO public.login_log VALUES ('d9df17f2-b45a-424a-8357-b280daf33cd9', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-20 15:42:02.79362', 'admin', '2025-10-20 15:42:02.79362');
INSERT INTO public.login_log VALUES ('14dd48dd-5984-44a8-82d4-4c9021cb0cb6', 'admin', '172.30.1.70', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 08:58:34.64348', 'admin', '2025-10-21 08:58:34.64348');
INSERT INTO public.login_log VALUES ('2e2d23b7-7b05-4c52-b0c4-2374749aa1ab', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 09:24:05.707139', 'admin', '2025-10-21 09:24:05.707139');
INSERT INTO public.login_log VALUES ('f9a4d1ad-7b8e-450f-91a1-a26baba8f8d8', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 09:31:31.765013', 'admin', '2025-10-21 09:31:31.765013');
INSERT INTO public.login_log VALUES ('a99d049b-2615-482d-bdad-63c662a3b36c', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 09:35:16.298915', 'admin', '2025-10-21 09:35:16.298915');
INSERT INTO public.login_log VALUES ('8e58c58d-7d11-45e2-b87d-61273e5120d6', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 09:41:38.760856', 'admin', '2025-10-21 09:41:38.760856');
INSERT INTO public.login_log VALUES ('1bbf297a-0191-4faf-ba27-3e7fdf390c3c', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 09:43:12.513497', 'admin', '2025-10-21 09:43:12.513497');
INSERT INTO public.login_log VALUES ('8f538059-737d-46d8-8b3d-3cd85e836da6', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 10:06:48.931239', 'admin', '2025-10-21 10:06:48.931239');
INSERT INTO public.login_log VALUES ('7ae7e297-8c50-4663-9b5b-b5360faa074f', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 10:12:52.799407', 'admin', '2025-10-21 10:12:52.799407');
INSERT INTO public.login_log VALUES ('b8c47380-e4b9-4c6b-a45e-11922bc16a96', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 13:19:52.933708', 'admin', '2025-10-21 13:19:52.933708');
INSERT INTO public.login_log VALUES ('d6e8b888-6299-432d-a3bb-7516fd527885', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 14:29:07.424826', 'admin', '2025-10-21 14:29:07.424826');
INSERT INTO public.login_log VALUES ('4ff6fea2-8719-4b5a-b106-cea08736019c', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-21 14:33:44.407313', 'hong', '2025-10-21 14:33:44.407313');
INSERT INTO public.login_log VALUES ('5ff647ed-cded-4f93-a03d-9962cd118938', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-21 14:36:54.933707', 'hong', '2025-10-21 14:36:54.933707');
INSERT INTO public.login_log VALUES ('1e1347c6-cd96-44fd-9e21-85c277311147', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 14:54:43.694852', 'admin', '2025-10-21 14:54:43.694852');
INSERT INTO public.login_log VALUES ('1c428e91-05d6-41ee-a913-d0527ac56719', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 15:00:11.072301', 'admin', '2025-10-21 15:00:11.072301');
INSERT INTO public.login_log VALUES ('bf5de406-5199-4cdc-935e-aacce86fda05', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', 'E9102', '로그인 정보가 잘못되었습니다.', 'hong', '2025-10-21 15:14:21.634456', 'hong', '2025-10-21 15:14:21.634456');
INSERT INTO public.login_log VALUES ('b2042ea2-7b3a-41d2-af94-cc75726f8e52', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-21 15:14:29.435721', 'hong', '2025-10-21 15:14:29.435721');
INSERT INTO public.login_log VALUES ('fd8d25ea-f2cb-4345-ab23-a18f8512a38f', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-21 15:16:38.029993', 'hong', '2025-10-21 15:16:38.029993');
INSERT INTO public.login_log VALUES ('a201a033-676c-401f-912b-f3fde360c8ef', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 16:42:25.592574', 'admin', '2025-10-21 16:42:25.592574');
INSERT INTO public.login_log VALUES ('a34958cc-29ac-464b-ab18-3a238d5945f8', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 16:42:43.168827', 'admin', '2025-10-21 16:42:43.168827');
INSERT INTO public.login_log VALUES ('d9bdfe36-a0b3-4f9e-b361-a5dfed870ada', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 16:48:41.374783', 'admin', '2025-10-21 16:48:41.374783');
INSERT INTO public.login_log VALUES ('78b661c9-c4fe-4024-bc79-7a34f565d957', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 16:51:04.585371', 'admin', '2025-10-21 16:51:04.585371');
INSERT INTO public.login_log VALUES ('39053f6c-5700-4148-9234-a9fd16fb5f57', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 16:52:50.641944', 'admin', '2025-10-21 16:52:50.641944');
INSERT INTO public.login_log VALUES ('70ed8234-cb5c-4a8c-96aa-79c746abd609', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 16:53:36.424983', 'admin', '2025-10-21 16:53:36.424983');
INSERT INTO public.login_log VALUES ('17d5548c-e87b-4d31-b6c2-ec759c4145f9', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 16:57:11.197925', 'admin', '2025-10-21 16:57:11.197925');
INSERT INTO public.login_log VALUES ('87e67027-40a9-4dba-9f1d-de024598f265', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 16:58:43.993318', 'admin', '2025-10-21 16:58:43.993318');
INSERT INTO public.login_log VALUES ('7aec8b5b-1bbc-4e4f-8a56-7ff294096178', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 17:05:11.403495', 'admin', '2025-10-21 17:05:11.403495');
INSERT INTO public.login_log VALUES ('985432b1-030c-44a3-853b-c0aa8594b7a3', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 17:05:22.179216', 'admin', '2025-10-21 17:05:22.179216');
INSERT INTO public.login_log VALUES ('e7546486-d9d8-44e1-acb2-18199a9e9194', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 17:07:02.369952', 'admin', '2025-10-21 17:07:02.369952');
INSERT INTO public.login_log VALUES ('1ce313a2-8b8c-4654-aa2e-e9e8053a9ace', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-21 17:20:33.719191', 'admin', '2025-10-21 17:20:33.719191');
INSERT INTO public.login_log VALUES ('a46aa992-4ccc-43dd-b98f-3c952029a46c', 'admin', '172.30.1.4', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-22 08:58:58.275723', 'admin', '2025-10-22 08:58:58.275723');
INSERT INTO public.login_log VALUES ('133eb884-9b55-4643-8c04-0a3bcdf6e935', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-22 09:04:23.378664', 'hong', '2025-10-22 09:04:23.378664');
INSERT INTO public.login_log VALUES ('473e09cf-d6f3-483f-a725-966ad32c723f', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-22 09:44:11.185506', 'admin', '2025-10-22 09:44:11.185506');
INSERT INTO public.login_log VALUES ('3ad90bd9-fecf-47d5-8ff8-bcaa41b2303e', 'admin', '172.30.1.4', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-22 12:41:42.622673', 'admin', '2025-10-22 12:41:42.622673');
INSERT INTO public.login_log VALUES ('9dfc0cf3-7b10-4434-b500-257f46fa8420', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-22 14:01:38.163773', 'hong', '2025-10-22 14:01:38.163773');
INSERT INTO public.login_log VALUES ('ddc195bc-90b0-413a-b880-05a0b4cf6180', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-22 14:02:00.687098', 'hong', '2025-10-22 14:02:00.687098');
INSERT INTO public.login_log VALUES ('8f4efebb-5a89-4b39-9a95-a617487dacaa', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-22 14:11:55.728687', 'hong', '2025-10-22 14:11:55.728687');
INSERT INTO public.login_log VALUES ('d91045ca-791a-480a-9cc8-b11031d72712', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-22 14:12:10.562358', 'hong', '2025-10-22 14:12:10.562358');
INSERT INTO public.login_log VALUES ('ab5ee0fa-a565-4c56-98a0-0eb1e586b0ba', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-22 14:23:45.934852', 'hong', '2025-10-22 14:23:45.934852');
INSERT INTO public.login_log VALUES ('031c841d-0e5d-4c11-a4eb-63d783f58824', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-22 14:24:33.165133', 'hong', '2025-10-22 14:24:33.165133');
INSERT INTO public.login_log VALUES ('624754dc-97a8-492e-90ab-286d99eecc5c', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-22 14:24:38.582379', 'admin', '2025-10-22 14:24:38.582379');
INSERT INTO public.login_log VALUES ('9158ddde-eed3-4125-bcae-7d5fe7e0f8bb', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-22 15:19:08.064422', 'admin', '2025-10-22 15:19:08.064422');
INSERT INTO public.login_log VALUES ('7bbb1c1f-64ba-42ab-a5ab-f727a6e8474e', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-22 17:31:04.546955', 'admin', '2025-10-22 17:31:04.546955');
INSERT INTO public.login_log VALUES ('b0a80974-c5da-4ff7-ae91-a5725f4ac6b2', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-22 17:57:35.310601', 'admin', '2025-10-22 17:57:35.310601');
INSERT INTO public.login_log VALUES ('94e558cf-bc22-4e73-99e5-d9bac95a8ad4', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 09:44:32.084332', 'admin', '2025-10-23 09:44:32.084332');
INSERT INTO public.login_log VALUES ('c2f44379-9cdf-4192-b446-9aac9358eb32', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 10:46:01.131437', 'admin', '2025-10-23 10:46:01.131437');
INSERT INTO public.login_log VALUES ('7d19e66f-6824-4250-8510-79de514fe9d1', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 10:47:12.303793', 'admin', '2025-10-23 10:47:12.303793');
INSERT INTO public.login_log VALUES ('4f73ae43-7875-41e5-aa04-01357082a8bb', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 10:48:53.196651', 'admin', '2025-10-23 10:48:53.196651');
INSERT INTO public.login_log VALUES ('8593bd5a-f3e9-47c1-b427-a03a2746d0eb', 'admin', '172.30.1.24', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 12:42:00.866879', 'admin', '2025-10-23 12:42:00.866879');
INSERT INTO public.login_log VALUES ('600c887b-350d-4c37-b73a-233a943458ad', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 13:12:54.373877', 'admin', '2025-10-23 13:12:54.373877');
INSERT INTO public.login_log VALUES ('0fb7f476-7a52-46f7-826a-f63e89204b17', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 13:19:28.382677', 'admin', '2025-10-23 13:19:28.382677');
INSERT INTO public.login_log VALUES ('075ec4bf-2183-4de8-bb0e-8b29c816a6b3', 'hong', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'hong', '2025-10-23 13:47:23.830385', 'hong', '2025-10-23 13:47:23.830385');
INSERT INTO public.login_log VALUES ('28dff989-744f-40e4-9065-e51da70e6512', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 13:47:35.935603', 'admin', '2025-10-23 13:47:35.935603');
INSERT INTO public.login_log VALUES ('9d9273f0-e5c6-4100-b00b-54631f3edd50', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 13:49:28.405105', 'admin', '2025-10-23 13:49:28.405105');
INSERT INTO public.login_log VALUES ('1d0d6ae2-11fe-4e2c-b722-98c4a766d764', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 14:03:55.378339', 'admin', '2025-10-23 14:03:55.378339');
INSERT INTO public.login_log VALUES ('1e5c6120-1ed9-40c3-aae2-2f6f200fb50d', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 14:04:40.541548', 'admin', '2025-10-23 14:04:40.541548');
INSERT INTO public.login_log VALUES ('337d2d36-2c6e-41ff-a7f3-874c6398014a', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 14:05:04.1561', 'admin', '2025-10-23 14:05:04.1561');
INSERT INTO public.login_log VALUES ('bb7e8557-c082-4e57-8ac2-69a503c46117', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 14:06:12.252575', 'admin', '2025-10-23 14:06:12.252575');
INSERT INTO public.login_log VALUES ('d62f7c96-099f-4ea8-b99e-69b09a22a2a0', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 14:07:01.271065', 'admin', '2025-10-23 14:07:01.271065');
INSERT INTO public.login_log VALUES ('1a75d9b4-cc6b-482c-b4d2-20af87f9e694', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 14:10:30.785306', 'admin', '2025-10-23 14:10:30.785306');
INSERT INTO public.login_log VALUES ('5248b1b8-92ca-45ec-afe6-b6f36e32c919', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 14:33:03.785934', 'admin', '2025-10-23 14:33:03.785934');
INSERT INTO public.login_log VALUES ('31d10d3b-b711-442e-bfe1-572dedb806fd', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 14:54:17.166091', 'admin', '2025-10-23 14:54:17.166091');
INSERT INTO public.login_log VALUES ('0d64a004-06d2-429c-b372-4e3910dfe5ba', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 15:49:56.482008', 'admin', '2025-10-23 15:49:56.482008');
INSERT INTO public.login_log VALUES ('d5446009-927e-477e-89b8-1df63b389d4c', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 16:46:14.901009', 'admin', '2025-10-23 16:46:14.901009');
INSERT INTO public.login_log VALUES ('51d75d89-2f27-4cc0-a6c9-6e597e81aa54', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', 'E9102', '로그인 정보가 잘못되었습니다.', 'admin', '2025-10-23 16:51:54.855969', 'admin', '2025-10-23 16:51:54.855969');
INSERT INTO public.login_log VALUES ('a76c3df6-4185-4c58-9aa5-506816cb986b', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-23 16:51:57.732765', 'admin', '2025-10-23 16:51:57.732765');
INSERT INTO public.login_log VALUES ('16160dfb-7aed-4560-a343-5307f575a96b', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-24 09:30:11.633818', 'admin', '2025-10-24 09:30:11.633818');
INSERT INTO public.login_log VALUES ('a4954850-a6e6-44f9-b2d9-26161905ef3b', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-24 10:46:59.360398', 'admin', '2025-10-24 10:46:59.360398');
INSERT INTO public.login_log VALUES ('58e30c78-2543-4d1b-b148-d25b2c97cc8d', 'admin', '172.30.1.76', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-24 13:04:43.088349', 'admin', '2025-10-24 13:04:43.088349');
INSERT INTO public.login_log VALUES ('7887c217-847e-45d4-b53c-98d4a6571ae2', 'admin', '172.30.1.19', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-24 15:12:38.929078', 'admin', '2025-10-24 15:12:38.929078');
INSERT INTO public.login_log VALUES ('258821cb-189e-4607-9ebc-b1faa278c8ef', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-24 15:18:45.056104', 'admin', '2025-10-24 15:18:45.056104');
INSERT INTO public.login_log VALUES ('062ee9e8-fe92-4c37-b2b6-b0418a8f7d03', 'admin', '172.30.1.38', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-24 16:16:47.817999', 'admin', '2025-10-24 16:16:47.817999');
INSERT INTO public.login_log VALUES ('26e5a1c1-9cbc-4153-804e-9d979b545fe1', 'admin', '172.30.1.4', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-27 09:00:58.090113', 'admin', '2025-10-27 09:00:58.090113');
INSERT INTO public.login_log VALUES ('e82e0e64-03e0-42b6-aedd-f0378d311da8', 'admin', '172.30.1.78', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-27 09:19:30.675407', 'admin', '2025-10-27 09:19:30.675407');
INSERT INTO public.login_log VALUES ('3e6d2f74-da25-475c-9cd5-9b1cc77692db', 'admin', '172.30.1.4', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-27 10:51:37.895398', 'admin', '2025-10-27 10:51:37.895398');
INSERT INTO public.login_log VALUES ('f2ccbc6e-219a-4d32-893f-d03f4488d82f', 'admin', '172.30.1.4', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36', '0000', '정상 처리 되었습니다.', 'admin', '2025-10-27 10:51:55.493695', 'admin', '2025-10-27 10:51:55.493695');


--
-- Data for Name: menu_mst; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.menu_mst VALUES ('37471E71-6484-F9C1-E063-8B11FD0A10DA', '공지사항', '공지사항', '', '/view/bbs/notice/noticeManagement', 2, '37471E71-6483-F9C1-E063-8B11FD0A10DA', 1, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:34:10.511579');
INSERT INTO public.menu_mst VALUES ('a97b1f1b-1d4b-4d03-aced-3a6e3c0e0816', '사용자 정보 수정', '사용자정보', '', '/view/dashboard/user/userInfo', 2, 'CE0D0492-3E24-4CC8-9116-F019E374A0F9', 1, 'N', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:04:43.729383', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:21:45.88426');
INSERT INTO public.menu_mst VALUES ('385BACF9-AF2C-1F8E-E063-8B11FD0AB6F1', 'HOME', '', '/static/images/icon_menu_M000000.svg', '/view/dashboard/dashboard', 1, 'D10640DE-B42A-411C-8F14-F84B2488CDC4', 1, 'N', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-25 09:39:20', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:29:54.656353');
INSERT INTO public.menu_mst VALUES ('cbff0fe6-2b65-475c-a4d6-bc9d014b7beb', 'Q&A', '', '', '/view/bbs/qna/qnaManagement', 2, '37471E71-6483-F9C1-E063-8B11FD0A10DA', 3, 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 13:10:07.722623', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 14:55:45.405628');
INSERT INTO public.menu_mst VALUES ('37471E71-647B-F9C1-E063-8B11FD0A10DA', '공통 코드 관리', '', '', '/view/system/commonCode/commonCode', 2, '37471E71-647A-F9C1-E063-8B11FD0A10DA', 1, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:16:43.813998');
INSERT INTO public.menu_mst VALUES ('377f4465-7033-406d-bed5-b08b34f75b77', '새 메뉴5', '', '', '', 2, '37471E71-6483-F9C1-E063-8B11FD0A10DA', 4, 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 13:35:24.362647', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 13:35:24.362647');
INSERT INTO public.menu_mst VALUES ('37471E71-647C-F9C1-E063-8B11FD0A10DA', '메뉴 관리', '', '', '/view/system/menu/menuManagement', 2, '37471E71-647A-F9C1-E063-8B11FD0A10DA', 2, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:16:47.582753');
INSERT INTO public.menu_mst VALUES ('37471E71-647D-F9C1-E063-8B11FD0A10DA', '관리자 관리', '', '', '/view/system/admin/adminManagement', 2, '37471E71-647A-F9C1-E063-8B11FD0A10DA', 3, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:16:53.38636');
INSERT INTO public.menu_mst VALUES ('37471E71-647A-F9C1-E063-8B11FD0A10DA', '시스템 관리', NULL, '/static/images/icon_menu_M001000.svg', NULL, 1, 'D10640DE-B42A-411C-8F14-F84B2488CDC4', 2, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00');
INSERT INTO public.menu_mst VALUES ('37471E71-6483-F9C1-E063-8B11FD0A10DA', '게시판 관리', NULL, '/static/images/icon_menu_M003000.svg', NULL, 1, 'D10640DE-B42A-411C-8F14-F84B2488CDC4', 3, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00');
INSERT INTO public.menu_mst VALUES ('374DD370-072A-47DE-9803-6693E0B02FBE', '업체 관리', '', '', '/view/stdrInfo/company/companyManagement', 2, '37471E71-649A-F9C1-E063-8B11FD0A10DA', 1, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-08-06 17:37:17', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:17:07.093738');
INSERT INTO public.menu_mst VALUES ('37471E71-649A-F9C1-E063-8B11FD0A10DA', '기준 정보 관리', '', '/static/images/icon_menu_M002000.svg', '', 1, 'D10640DE-B42A-411C-8F14-F84B2488CDC4', 4, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 15:17:23.944378');
INSERT INTO public.menu_mst VALUES ('D10640DE-B42A-411C-8F14-F84B2488CDC4', 'SYSTEM', '', '', '', 0, NULL, 1, 'N', 'N', '353CE53D-5DF0-11F0-93D7-506B8DEDD0A6', '2025-08-29 17:45:13', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 10:35:15.834495');
INSERT INTO public.menu_mst VALUES ('CE0D0492-3E24-4CC8-9116-F019E374A0F9', '사용자 정보 관리', '', '/static/images/icon_menu_M001000.svg', '', 1, 'D10640DE-B42A-411C-8F14-F84B2488CDC4', 99, 'N', 'N', '353CE53D-5DF0-11F0-93D7-506B8DEDD0A6', '2025-07-17 10:07:31', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 11:21:55.283172');
INSERT INTO public.menu_mst VALUES ('bcdb914c-9579-4d97-846f-d4f0c074cfbd', 'Dashboard', '', '', '/view/dashboard/dashboard', 2, '385BACF9-AF2C-1F8E-E063-8B11FD0AB6F1', 1, 'N', 'N', 'e54a40a0-29e9-405d-85c3-1933ad7732e2', '2025-10-22 14:06:18.415184', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:20:30.337072');
INSERT INTO public.menu_mst VALUES ('a8900056-e949-4900-a07b-4bbe44f4309c', '수수료 관리', '', '', '/view/stdrInfo/fee/feeManagement', 2, '37471E71-649A-F9C1-E063-8B11FD0A10DA', 2, 'Y', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-15 16:33:55.891622', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:30:17.277839');
INSERT INTO public.menu_mst VALUES ('579615D9-B9AE-499A-B4D0-535E2707C90A', 'FAQ', 'FAQ', '', '/view/bbs/faq/faqManagement', 2, '37471E71-6483-F9C1-E063-8B11FD0A10DA', 2, 'Y', 'N', '353CE53D-5DF0-11F0-93D7-506B8DEDD0A6', '2025-07-24 13:00:33', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 16:03:08.694116');
INSERT INTO public.menu_mst VALUES ('37471E71-647E-F9C1-E063-8B11FD0A10DA', '권한 관리', '', '', '/view/system/adminAuth/adminAuthManagement', 2, '37471E71-647A-F9C1-E063-8B11FD0A10DA', 4, 'Y', 'N', '376EBB8E-C955-0F51-E063-8B11FD0AB69D', '2025-06-10 12:39:00', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-24 09:52:47.78928');


--
-- Data for Name: qna; Type: TABLE DATA; Schema: public; Owner: daon
--

INSERT INTO public.qna VALUES ('76d82bfb-8b9d-4acd-a531-3f4a0383638d', NULL, 'Y', '제목8', '제목', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:27.459253', NULL, NULL, NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:27.459253', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:27.459253');
INSERT INTO public.qna VALUES ('d9a45704-bc37-4f7a-a184-e20bbba3f421', NULL, 'Y', '1_제목', '1_질문', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:01:12.116571', '1_답변_2_2', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:57.813719', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:01:12.116571', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:57.813719');
INSERT INTO public.qna VALUES ('9d7b9ff4-5e00-4f60-9acb-af793280ef03', NULL, 'Y', '제목7', '', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:25:48.189037', NULL, NULL, NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:25:48.189037', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:54:04.688822');
INSERT INTO public.qna VALUES ('c4072643-22a0-4f22-97e7-25dcda147ee3', NULL, 'Y', 'ㄴㄴ', '?', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:09:31.677891', NULL, NULL, NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:09:31.677891', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:54:18.339058');
INSERT INTO public.qna VALUES ('209bf04f-72ab-4aab-b9ec-4a7af58f42af', NULL, 'Y', '4_제목', '4_제목', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:09:21.688499', NULL, NULL, NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:09:21.688499', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:54:18.371654');
INSERT INTO public.qna VALUES ('e45deb55-a4e4-44da-bb63-64b74b752dd7', NULL, 'Y', '제목7', '제목', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:22.485058', '', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:54:31.508039', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:22.485058', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:54:31.508039');
INSERT INTO public.qna VALUES ('353be6fe-42c1-4dc8-a3d7-2a14b38e2cfd', NULL, 'Y', '제목', '답', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:59:59.684046', NULL, NULL, NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:59:59.684046', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:59:59.684046');
INSERT INTO public.qna VALUES ('38b43863-a9f0-41f1-b34e-99843dd0235c', NULL, 'Y', '3_제목', '3_질문', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:01:24.354732', NULL, NULL, NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:01:24.354732', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:12:13.871814');
INSERT INTO public.qna VALUES ('e071bbbb-8619-4bf4-b053-a97129854034', NULL, 'Y', '4_제목_2', '4_질문_2', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:12:30.228255', '4_답변_2', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:13:21.859733', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:12:30.228255', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:08:37.483574');
INSERT INTO public.qna VALUES ('55600b79-dec6-48fb-80f6-37131ecc6dc1', NULL, 'Y', '4_제목', '4_제목', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:08:46.847668', NULL, NULL, NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:08:46.847668', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:08:46.847668');
INSERT INTO public.qna VALUES ('0e488721-d338-4706-8951-45cc67eaafaa', NULL, 'Y', '제목10', '제목', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:37.012188', NULL, NULL, NULL, 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:37.012188', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:50:13.970142');
INSERT INTO public.qna VALUES ('07f915a3-d6f8-4231-b5c7-8213bc241bb0', NULL, 'Y', '제목내용', 'ㅇㅇ', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:12:44.990619', '수정', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:25:12.205623', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:12:44.990619', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:25:12.205623');
INSERT INTO public.qna VALUES ('774974ed-9d3e-4d1d-a4f4-3b6d4566ef6d', NULL, 'Y', '제목9', '제목', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:31.876423', 'eklq?
', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:41:30.400642', 'Y', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:27:31.876423', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-22 17:50:13.977928');
INSERT INTO public.qna VALUES ('42de3777-19d9-4e42-8b38-8ed43e290263', NULL, 'Y', '제목6', '제목6', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:25:42.217341', NULL, NULL, NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:25:42.217341', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 16:25:42.217341');
INSERT INTO public.qna VALUES ('6bb7ba9c-4c48-44f1-96d3-f78a97196e1a', NULL, 'Y', '988', '888', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:18:23.80674', '888', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:18:30.183954', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:18:23.80674', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 13:18:30.183954');
INSERT INTO public.qna VALUES ('b1fbe4de-a76d-4411-a122-8dac22d4c015', NULL, 'Y', '6', '7', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:25:51.55272', NULL, NULL, NULL, 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:25:51.55272', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 14:25:51.55272');
INSERT INTO public.qna VALUES ('f9bbe09a-c328-4671-bc2b-f658775cff70', NULL, 'Y', '2_제목', '2_질문', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:01:19.693185', '2_답_&amp;&amp;&amp;&amp;', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:11:29.97928', 'N', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-20 15:01:19.693185', '13d70361-2fbf-40cb-9121-50e1d21d81e7', '2025-10-23 15:11:29.97928');


--
-- Name: access_log access_log_admin_uuid_key; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.access_log
    ADD CONSTRAINT access_log_admin_uuid_key UNIQUE (admin_uuid);


--
-- Name: access_log access_log_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.access_log
    ADD CONSTRAINT access_log_pkey PRIMARY KEY (access_log_uuid);


--
-- Name: admin_auth_grp_dtl admin_auth_grp_dtl_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.admin_auth_grp_dtl
    ADD CONSTRAINT admin_auth_grp_dtl_pkey PRIMARY KEY (admin_auth_uuid);


--
-- Name: admin_auth_grp_mst admin_auth_grp_mst_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.admin_auth_grp_mst
    ADD CONSTRAINT admin_auth_grp_mst_pkey PRIMARY KEY (admin_auth_grp_uuid);


--
-- Name: admin_mst admin_mst_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.admin_mst
    ADD CONSTRAINT admin_mst_pkey PRIMARY KEY (admin_uuid);


--
-- Name: auth_menu_mpp auth_menu_mpp_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.auth_menu_mpp
    ADD CONSTRAINT auth_menu_mpp_pkey PRIMARY KEY (admin_auth_menu_mpp_uuid);


--
-- Name: board board_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.board
    ADD CONSTRAINT board_pkey PRIMARY KEY (board_uuid);


--
-- Name: comm_cd_dtl comm_cd_dtl_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.comm_cd_dtl
    ADD CONSTRAINT comm_cd_dtl_pkey PRIMARY KEY (comm_cd_dtl_uuid);


--
-- Name: comm_cd_mst comm_cd_mst_comm_cd_grp_id_key; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.comm_cd_mst
    ADD CONSTRAINT comm_cd_mst_comm_cd_grp_id_key UNIQUE (comm_cd_grp_id);


--
-- Name: comm_cd_mst comm_cd_mst_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.comm_cd_mst
    ADD CONSTRAINT comm_cd_mst_pkey PRIMARY KEY (comm_cd_grp_uuid);


--
-- Name: company_his company_hist_pk; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.company_his
    ADD CONSTRAINT company_hist_pk PRIMARY KEY (company_his_uuid);


--
-- Name: company_mst company_mst_pk; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.company_mst
    ADD CONSTRAINT company_mst_pk PRIMARY KEY (company_uuid);


--
-- Name: faq faq_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.faq
    ADD CONSTRAINT faq_pkey PRIMARY KEY (faq_uuid);


--
-- Name: fee_mst fee_mst_unique; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.fee_mst
    ADD CONSTRAINT fee_mst_unique UNIQUE (fee_uuid);


--
-- Name: file_mst file_mst_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.file_mst
    ADD CONSTRAINT file_mst_pkey PRIMARY KEY (file_uuid);


--
-- Name: locale_message_mst locale_message_mst_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.locale_message_mst
    ADD CONSTRAINT locale_message_mst_pkey PRIMARY KEY (locale_msg_mst_uuid);


--
-- Name: login_log login_log_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.login_log
    ADD CONSTRAINT login_log_pkey PRIMARY KEY (login_log_uuid);


--
-- Name: menu_mst menu_mst_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.menu_mst
    ADD CONSTRAINT menu_mst_pkey PRIMARY KEY (menu_uuid);


--
-- Name: qna qna_pkey; Type: CONSTRAINT; Schema: public; Owner: daon
--

ALTER TABLE ONLY public.qna
    ADD CONSTRAINT qna_pkey PRIMARY KEY (qna_uuid);


--
-- PostgreSQL database dump complete
--

\unrestrict 4RUmIfgigYbbo6KVObRHp3IJ51sJUFEHgaWWvANynECpDVlg8eR1tbO62tBqKxW

