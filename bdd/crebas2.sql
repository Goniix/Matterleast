/*==============================================================*/
/* Nom de SGBD :  PostgreSQL 8                                  */
/* Date de cr�ation :  26/02/2025 21:18:10                      */
/*==============================================================*/


drop table if exists FRIEND_WITH cascade;

drop table if exists GROUPCHAT cascade;

drop table if exists IMG_SENT_IN cascade;

drop table if exists MEMBER_OF cascade;

drop table if exists MESSAGE cascade;

drop table if exists MLUSER cascade;

drop table if exists PICTURES cascade;

/*==============================================================*/
/* Table : FRIEND_WITH                                          */
/*==============================================================*/
create table FRIEND_WITH (
   UID                  VARCHAR(16)          not null,
   FRIEND_UID           VARCHAR(16)          not null,
   constraint PK_FRIEND_WITH primary key (UID, FRIEND_UID)
);

/*==============================================================*/
/* Table : GROUPCHAT                                            */
/*==============================================================*/
create table GROUPCHAT (
   GID                  SERIAL               not null,
   OWNER_UID            VARCHAR(16)          not null,
   IID                  INT4                 not null,
   GROUP_NAME           VARCHAR(16)          null,
   constraint PK_GROUPCHAT primary key (GID)
);

/*==============================================================*/
/* Table : IMG_SENT_IN                                          */
/*==============================================================*/
create table IMG_SENT_IN (
   IID                  INT4                 not null,
   GID                  INT4                 not null,
   constraint PK_IMG_SENT_IN primary key (IID, GID)
);

/*==============================================================*/
/* Table : MEMBER_OF                                            */
/*==============================================================*/
create table MEMBER_OF (
   UID                  VARCHAR(16)          not null,
   GID                  INT4                 not null,
   constraint PK_MEMBER_OF primary key (UID, GID)
);

/*==============================================================*/
/* Table : MESSAGE                                              */
/*==============================================================*/
create table MESSAGE (
   MID                  SERIAL               not null,
   AUTHOR_UID           VARCHAR(16)          not null,
   SENT_IN_GID          INT4                 not null,
   CONTENT              TEXT                 null,
   DATE                 DATE                 null,
   constraint PK_MESSAGE primary key (MID)
);

/*==============================================================*/
/* Table : MLUSER                                               */
/*==============================================================*/
create table MLUSER (
   UID                  VARCHAR(16)          not null,
   IID                  INT4                 not null,
   PSEUDO               VARCHAR(16)          not null,
   EMAIL                VARCHAR(32)          not null,
   PASSWORD             VARCHAR(32)          null,
   constraint PK_MLUSER primary key (UID)
);

/*==============================================================*/
/* Table : PICTURES                                             */
/*==============================================================*/
create table PICTURES (
   IID                  SERIAL               not null,
   IMAGE                BYTEA          null,
   IMAGE_TYPE           VARCHAR(4)           null,
   constraint PK_PICTURES primary key (IID)
);

alter table FRIEND_WITH
   add constraint FK_FRIEND_W_FRIEND_MLUSER foreign key (FRIEND_UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table FRIEND_WITH
   add constraint FK_FRIEND_W_MLUSER_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table GROUPCHAT
   add constraint FK_GROUPCHA_HAS_GROUP_PICTURES foreign key (IID)
      references PICTURES (IID)
      on delete cascade on update cascade;

alter table GROUPCHAT
   add constraint FK_GROUPCHA_OWNER_OF_MLUSER foreign key (OWNER_UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table IMG_SENT_IN
   add constraint FK_IMG_SENT_IMG_SENT__GROUPCHA foreign key (GID)
      references GROUPCHAT (GID)
      on delete cascade on update cascade;

alter table IMG_SENT_IN
   add constraint FK_IMG_SENT_IMG_SENT__PICTURES foreign key (IID)
      references PICTURES (IID)
      on delete cascade on update cascade;

alter table MEMBER_OF
   add constraint FK_MEMBER_O_MEMBER_OF_GROUPCHA foreign key (GID)
      references GROUPCHAT (GID)
      on delete cascade on update cascade;

alter table MEMBER_OF
   add constraint FK_MEMBER_O_MEMBER_OF_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table MESSAGE
   add constraint FK_MESSAGE_AUTHOR_OF_MLUSER foreign key (AUTHOR_UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table MESSAGE
   add constraint FK_MESSAGE_SENT_IN_GROUPCHA foreign key (SENT_IN_GID)
      references GROUPCHAT (GID)
      on delete cascade on update cascade;

alter table MLUSER
   add constraint FK_MLUSER_HAS_PROFI_PICTURES foreign key (IID)
      references PICTURES (IID)
      on delete cascade on update cascade;

