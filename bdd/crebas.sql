/*==============================================================*/
/* Nom de SGBD :  PostgreSQL 8                                  */
/* Date de création :  12/02/2025 14:16:20                      */
/*==============================================================*/


drop table FRIEND_WITH;

drop table GROUPCHAT;

drop table MEMBER_OF;

drop table MESSAGE;

drop table MLUSER;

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
   GROUP_NAME           VARCHAR(16)          null,
   constraint PK_GROUPCHAT primary key (GID)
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
   PSEUDO               VARCHAR(16)          not null,
   EMAIL                VARCHAR(32)          not null,
   PASSWORD             VARCHAR(32)          null,
   constraint PK_MLUSER primary key (UID)
);

alter table FRIEND_WITH
   add constraint FK_FRIEND_W_FRIEND_MLUSER foreign key (FRIEND_UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table FRIEND_WITH
   add constraint FK_FRIEND_W_MLUSER_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table GROUPCHAT
   add constraint FK_GROUPCHA_OWNER_OF_MLUSER foreign key (OWNER_UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table MEMBER_OF
   add constraint FK_MEMBER_O_MEMBER_OF_GROUPCHA foreign key (GID)
      references GROUPCHAT (GID)
      on delete restrict on update restrict;

alter table MEMBER_OF
   add constraint FK_MEMBER_O_MEMBER_OF_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table MESSAGE
   add constraint FK_MESSAGE_AUTHOR_OF_MLUSER foreign key (AUTHOR_UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table MESSAGE
   add constraint FK_MESSAGE_SENT_IN_GROUPCHA foreign key (SENT_IN_GID)
      references GROUPCHAT (GID)
      on delete restrict on update restrict;

